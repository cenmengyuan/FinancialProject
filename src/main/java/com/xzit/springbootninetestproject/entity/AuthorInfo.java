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
import java.time.LocalDateTime;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.entity
 * @author= cenMengYuan
 * @date=2025/9/9
 * @Version=1.0
 */
@Data
@TableName(value = "author")
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class AuthorInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private int id;

    @TableField(value = "uname")
    private String userName;

    @TableField(value = "pwd")
    private String passWord;

    @TableField(value = "lasttime")
    private LocalDateTime lastTime;

}
