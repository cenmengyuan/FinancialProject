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
@TableName(value = "sys_dict")
public class Dict implements Serializable {

    private static final long serialVersionUID = 1L;

    //字典唯一ID标识
    private Long id;

    //字典类型
    private String dictType;

    //字典编码
    private String dictCode;

    //字典值
    private String dictValue;

    //排序
    private Integer sort;

    //备注
    private String remark;

}
