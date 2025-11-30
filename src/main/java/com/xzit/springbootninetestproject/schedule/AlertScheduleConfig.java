package com.xzit.springbootninetestproject.schedule;

import com.xzit.springbootninetestproject.service.AlertService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.schedule
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@Component
@Slf4j
public class AlertScheduleConfig {

    @Autowired
    private AlertService alertService;

    /**
     * 每30分钟执行一次同步任务
     */
    @Scheduled(cron = "0 0/30 * * * *") // 30分钟
    public void syncAlertsTask() {
        try {
            alertService.syncAlertsToDatabase();
            log.info("告警数据同步完成: {}", LocalDateTime.now());
        } catch (Exception e) {
            log.error("告警数据同步失败: {}", e.getMessage(), e);
            // 可以添加重试机制或告警通知
        }
    }

}
