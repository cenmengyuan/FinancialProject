package com.xzit.springbootninetestproject.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.entity
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "alerts")
public class Alert implements Serializable {

    private static final long serialVersionUID = 1L;

    //告警唯一ID
    private String id;

    //设备ID
    private String deviceId;

    //告警类型
    private String alertType;

    //告警信息
    private String message;

    //严重程度（CRITIAL,MAJOR,MINOR,WARNING）
    private String severity;

    //告警时间戳
    private Long timestamp;

    //是否已经确认
    private Boolean acknowledge = false;

}
