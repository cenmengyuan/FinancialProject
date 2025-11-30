package com.xzit.springbootninetestproject.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xzit.springbootninetestproject.entity.Alert;
import com.xzit.springbootninetestproject.entity.PageData;

import java.util.List;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.service
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
public interface AlertService extends IService<Alert> {

    /**
     * 创建新告警 (写入Redis中)
     * @param alert 告警信息
     */
    void createAlert(Alert alert);

    /**
     * 获取最新的告警（从Redis中查询）
     * @param sinceTime 指定时间戳开始
     * @param limit 数量
     * @return 返回相应的告警信息集合
     */
    List<Alert> getRecentAlerts(long sinceTime, int limit);

    /**
     * 获取特定设备的告警（从Redis中查询）
     * @param deviceId 设备ID
     * @param sinceTime 开始时间戳
     * @param limit 数量
     * @return 返回相应的告警信息集合
     */
    List<Alert> getRecentAlertsByDevice(String deviceId, long sinceTime, int limit);


    /**
     * 获取历史告警记录（从Mysql中查询）
     * @param deviceId 设备ID
     * @param severity 设备严重程度
     * @param startTime 开始时间戳
     * @param endTime 结束时间戳
     * @param page 第几页
     * @param size 每页的大小
     * @return 返回分页数据包装类
     */
    PageData<Alert> getHistoricalAlerts(String deviceId, String severity,
                                        Long startTime, Long endTime,
                                        int page, int size);


    /**
     * 同步告警到Mysql中（每30分钟执行一次）
     * 获取的不是最新的30分钟的数据，而是同步30分钟前到60分钟前产生的数据，给系统留出缓冲时间
     */
    void syncAlertsToDatabase();

}
