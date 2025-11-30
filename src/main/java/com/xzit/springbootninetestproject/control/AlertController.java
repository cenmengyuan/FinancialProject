package com.xzit.springbootninetestproject.control;

import com.xzit.springbootninetestproject.entity.Alert;
import com.xzit.springbootninetestproject.entity.PageData;
import com.xzit.springbootninetestproject.service.AlertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.LinkedList;
import java.util.List;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.control
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@RestController
@RequestMapping("/alerts")
public class AlertController {

    @Autowired
    private AlertService alertService;

    /**
     * 创建新告警（写入Redis）
     */
    @PostMapping("/createAlert")
    public ResponseEntity<Alert> createAlert(@RequestBody Alert alert) {
        alertService.createAlert(alert);
        return ResponseEntity.ok(alert);
    }

    /**
     * 获取最新告警数据（从Redis查询，最近30分钟）
     */
    @GetMapping("/recent")
    public ResponseEntity<List<Alert>> getRecentAlerts(
            @RequestParam(required = false) String deviceId,
            @RequestParam(defaultValue = "100") int limit) {

        //1. 计算30分钟前的时间戳
        long thirtyMinutesAgo = System.currentTimeMillis() - (30 * 60 * 1000);

        List<Alert> alerts = new LinkedList<>();
        if (deviceId != null) {
            //2.1 查询特定设备的最新告警
            alerts = alertService.getRecentAlertsByDevice(deviceId, thirtyMinutesAgo, limit);
        } else {
            //2.2 查询所有设备的最新告警
            alerts = alertService.getRecentAlerts(thirtyMinutesAgo, limit);
        }

        return ResponseEntity.ok(alerts);
    }

    /**
     * 获取历史告警数据（从MySQL查询）
     */
    @GetMapping("/history")
    public ResponseEntity<PageData<Alert>> getHistoryAlerts(
            @RequestParam(required = false) String deviceId,
            @RequestParam(required = false) String severity,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size) {

        //1. 将LocalDateTime转换为时间戳
        Long startTimestamp = startTime != null ? startTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() : null;
        Long endTimestamp = endTime != null ? endTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() : null;

        //2. 确保不查询最近30分钟的数据（这部分数据应该在Redis中）
        long thirtyMinutesAgo = System.currentTimeMillis() - (30 * 60 * 1000);
        if (endTimestamp == null || endTimestamp > thirtyMinutesAgo) {
            endTimestamp = thirtyMinutesAgo;
        }

        //3. 根据条件查询指定时间内容的历史告警信息然后返回封装的分页数据
        PageData<Alert> alerts = alertService.getHistoricalAlerts(
                deviceId, severity, startTimestamp, endTimestamp, page, size);

        return ResponseEntity.ok(alerts);
    }

}