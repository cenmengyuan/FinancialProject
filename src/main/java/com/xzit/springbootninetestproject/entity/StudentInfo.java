package com.xzit.springbootninetestproject.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.entity
 * @author= cenMengYuan
 * @date=2025/9/9
 * @Version=1.0
 */
@Data
@TableName(value = "student")
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class StudentInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private int id;

    @TableField(value = "name")
    private String nameInfo; // 如果这里不配置value，那么将会使用默认行为将nameInfo转换为：name_info

    private int age;

    private int gender;

    @TableField(exist = false)
    private String description;
}
