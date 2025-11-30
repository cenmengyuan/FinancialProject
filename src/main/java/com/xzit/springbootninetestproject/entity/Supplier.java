package com.xzit.springbootninetestproject.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.entity
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@Data
@TableName(value = "supplier")
public class Supplier implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String contactPerson;
    private String phone;
    private String address;
    private String bankAccount;

    // 乐观锁版本号字段
    @Version
    @TableField(fill = FieldFill.INSERT) // 插入时自动填充默认值0
    private Integer version;

    @TableLogic // 逻辑删除注解
    private Integer isDeleted;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

}
