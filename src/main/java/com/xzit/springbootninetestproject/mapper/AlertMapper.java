package com.xzit.springbootninetestproject.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xzit.springbootninetestproject.entity.Alert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.mapper
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@Mapper
public interface AlertMapper extends BaseMapper<Alert> {

    /**
     * 该方法通过参数中的告警信息集合，批量插入到数据库中
     * @param alerts
     */
    void batchInsert(List<Alert> alerts);

    /**
     * 该方法根据下列多种参数信息查询数据库中所有满足条件的信息
     * @param deviceId 设备ID
     * @param severity 设备严重程度
     * @param startTime 开始时间戳
     * @param endTime 结束时间戳
     * @param offset 起始页
     * @param size 每页大小
     * @return
     */
    List<Alert> selectAlerts(@Param("deviceId") String deviceId,
                             @Param("severity") String severity,
                             @Param("startTime") Long startTime,
                             @Param("endTime") Long endTime,
                             @Param("offset") int offset,
                             @Param("size") int size);


    /**
     * 该方法根据下列多种参数信息查询满足条件的告警信息数量
     * @param deviceId 设备ID
     * @param severity 设备严重程度
     * @param startTime 开始时间戳
     * @param endTime 结束时间戳
     * @return
     */
    long countAlerts(@Param("deviceId") String deviceId,
                     @Param("severity") String severity,
                     @Param("startTime") Long startTime,
                     @Param("endTime") Long endTime);

}
