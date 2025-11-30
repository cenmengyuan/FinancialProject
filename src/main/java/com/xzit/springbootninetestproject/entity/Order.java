package com.xzit.springbootninetestproject.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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
@TableName(value = "erp_order")
public class Order {
    private Long id;
    private String orderNumber;
    private String status;        // 存储的是字典编码， "1","2","3","4"
    private String paymentStatus; // 存储的是字典编码， "0","1"

    // 以下是需要返回给前端的“翻译后”的字段，它们不对应数据库列
    @TableField(exist = false) // MyBatis-Plus注解，表示非数据库字段
    private String statusValue;
    @TableField(exist = false)
    private String paymentStatusValue;
}
