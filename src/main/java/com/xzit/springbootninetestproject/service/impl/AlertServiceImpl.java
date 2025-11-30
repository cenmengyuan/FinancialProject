package com.xzit.springbootninetestproject.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xzit.springbootninetestproject.entity.Alert;
import com.xzit.springbootninetestproject.entity.MsgResult;
import com.xzit.springbootninetestproject.entity.PageData;
import com.xzit.springbootninetestproject.mapper.AlertMapper;
import com.xzit.springbootninetestproject.service.AlertService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.service.impl
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@Service
@Slf4j
public class AlertServiceImpl
        extends ServiceImpl<AlertMapper, Alert>
        implements AlertService {

    private static final String ALERT_IDS_KEY = "alerts:ids";
    private static final String ALERT_DETAILS_KEY_PREFIX = "alert:";
    private static final long SYNC_RETENTION_MINUTES = 30; //同步前数据保留30分钟

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    @Qualifier("alertMapper")
    private AlertMapper alertMapper;

    /**
     * 创建新告警 (写入Redis中)
     *
     * @param alert 告警信息
     */
    @Override
    public void createAlert(Alert alert) {
        //1. 生成唯一告警ID
        if (alert.getId() == null) {
            alert.setId(UUID.randomUUID().toString());
        }

        //2. 生成当前时间戳
        if (alert.getTimestamp() == null) {
            alert.setTimestamp(System.currentTimeMillis());
        }

        //3. 将当前的告警ID和时间戳分别作为分数和值，存放到Redis的zset当中
        redisTemplate.opsForZSet().add(ALERT_IDS_KEY, alert.getId(), alert.getTimestamp());

        //4. 存储告警详情到Redis的Hash当中
        String alertKey = ALERT_DETAILS_KEY_PREFIX + alert.getId();
        redisTemplate.opsForHash().putAll(alertKey, alertToMap(alert));

        //5. 为告警详情信息设置过期时间（略大于同步间隔），作为设置备选方案（当同步数据库失败后）
        redisTemplate.expire(alertKey, SYNC_RETENTION_MINUTES + 5, TimeUnit.MINUTES);
    }

    /**
     * 获取最新的告警（从Redis中查询）
     *
     * @param sinceTime 指定时间戳开始
     * @param limit     数量
     * @return 返回相应的告警信息集合
     */
    @Override
    public List<Alert> getRecentAlerts(long sinceTime, int limit) {
        //从Redis中的Zset中获取指定时间后的告警ID
        Set<Object> alertIds = redisTemplate.opsForZSet().
                rangeByScore(ALERT_IDS_KEY, sinceTime, Double.MAX_VALUE, 0, limit);

        //然后调用getAlertsByIds方法得到告警ID对应的告警详情
        return getAlertsByIds(alertIds);
    }

    /**
     * 获取特定设备的告警（从Redis中查询）
     *
     * @param deviceId  设备ID
     * @param sinceTime 开始时间戳
     * @param limit     数量
     * @return 返回相应的告警信息集合
     */
    @Override
    public List<Alert> getRecentAlertsByDevice(String deviceId, long sinceTime, int limit) {
        List<Alert> recentAlerts = getRecentAlerts(sinceTime, limit);
        List<Alert> realAlertsByDeviceId = new LinkedList<>();
        for (Alert recentAlert : recentAlerts) {
            if (recentAlert.getDeviceId().equals(deviceId)) {
                realAlertsByDeviceId.add(recentAlert);
            }
        }
        return realAlertsByDeviceId;
    }

    /**
     * 获取历史告警记录（从Mysql中查询）
     *
     * @param deviceId  设备ID
     * @param severity  设备严重程度
     * @param startTime 开始时间戳
     * @param endTime   结束时间戳
     * @param page      第几页
     * @param size      每页的大小
     * @return 返回分页数据包装类
     */
    @Override
    public PageData<Alert> getHistoricalAlerts(String deviceId,
                                               String severity,
                                               Long startTime,
                                               Long endTime,
                                               int page,
                                               int size) {
        //1. 计算分页起始参数
        int offset = page * size;

        //2. 根据方法提供的参数查询数据
        List<Alert> alertList = alertMapper.selectAlerts(deviceId, severity, startTime, endTime, offset, size);

        //3. 根据方法提供的参数查询总数
        long total = alertMapper.countAlerts(deviceId, severity, startTime, endTime);

        //4. 计算总页数
        int totalPages = (int) Math.ceil((double) total / size);

        //最后. 返回封装的分页数据
        return new PageData<>(alertList,page,size,total,totalPages);
    }

    /**
     * 同步告警到Mysql中（每30分钟执行一次）
     * 获取的不是最新的30分钟的数据，而是同步30分钟前到60分钟前产生的数据，给系统留出缓冲时间
     */
    @Override
    @Transactional(isolation = Isolation.READ_COMMITTED, timeout = 30)
    public void syncAlertsToDatabase() {
        try {
            //1. 计算时间范围：60分钟前到30分钟前
            long sixtyMinutesAgo = System.currentTimeMillis() - (60 * 60 * 1000);
            long thirtyMinutesAgo = System.currentTimeMillis() - (30 * 60 * 1000);

            //2. 从Redis中的Zset中获取在特定时间节点后所有的告警ID列表
            Set<ZSetOperations.TypedTuple<Object>> typedTuples = redisTemplate.
                    opsForZSet().
                    rangeByScoreWithScores(ALERT_IDS_KEY, sixtyMinutesAgo, thirtyMinutesAgo);

            //3. 根据告警ID列表得到详细的告警信息，然后将这些信息同步到数据库中;
            if (typedTuples != null && !typedTuples.isEmpty()) {
                List<Alert> alertsToSync = new ArrayList<>();
                List<String> alertIdsToRemove = new ArrayList<>();

                for (ZSetOperations.TypedTuple<Object> typedTuple : typedTuples) {
                    String alertId = (String) typedTuple.getValue();
                    String alertKey = ALERT_DETAILS_KEY_PREFIX + alertId;
                    Map<Object, Object> alertMap = redisTemplate.opsForHash().entries(alertKey);

                    if (!alertMap.isEmpty()) {
                        alertsToSync.add(mapToAlert(alertMap));
                        alertIdsToRemove.add(alertId);
                        //3.1 从Redis的Hash中删除已同步的告警详情
                        redisTemplate.delete(alertKey);
                    }
                }

                //批量插入到数据库中
                if (!alertsToSync.isEmpty()) {
                    alertMapper.batchInsert(alertsToSync);
                    //3.2 从Redis的Zset中删除已经同步的告警ID
                    redisTemplate.opsForZSet().remove(ALERT_IDS_KEY, alertIdsToRemove.toArray());
                }
            }
        } catch (Exception e) {
            // 系统异常，自动回滚（@Transactional默认对RuntimeException回滚）
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            log.error("---- 异常信息：{} ----",e.getMessage());
        }
    }

    /**
     * 辅助方法：通过告警ID列表获取告警详情
     *
     * @param alertIds 告警ID列表
     * @return 返回告警详情集合
     */
    private List<Alert> getAlertsByIds(Set<Object> alertIds) {
        List<Alert> alertList = new LinkedList<>();
        if (alertIds != null) {
            for (Object alertId : alertIds) {
                String alertIdKey = ALERT_DETAILS_KEY_PREFIX + alertId;
                Map<Object, Object> objectMap = redisTemplate.opsForHash().entries(alertIdKey);
                if (!objectMap.isEmpty()) {
                    alertList.add(mapToAlert(objectMap));
                }
            }
        }
        return alertList;
    }

    // 辅助方法：Alert对象转Map
    private Map<String, Object> alertToMap(Alert alert) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", alert.getId());
        map.put("deviceId", alert.getDeviceId());
        map.put("alertType", alert.getAlertType());
        map.put("message", alert.getMessage());
        map.put("severity", alert.getSeverity());
        map.put("timestamp", alert.getTimestamp().toString());
        map.put("acknowledged", alert.getAcknowledge().toString());
        return map;
    }

    // 辅助方法：Map转Alert对象
    private Alert mapToAlert(Map<Object, Object> map) {
        Alert alert = new Alert();
        alert.setId((String) map.get("id"));
        alert.setDeviceId((String) map.get("deviceId"));
        alert.setAlertType((String) map.get("alertType"));
        alert.setMessage((String) map.get("message"));
        alert.setSeverity((String) map.get("severity"));
        alert.setTimestamp(Long.parseLong((String) map.get("timestamp")));
        alert.setAcknowledge(Boolean.parseBoolean((String) map.get("acknowledged")));
        return alert;
    }
}
