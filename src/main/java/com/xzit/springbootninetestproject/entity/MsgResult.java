package com.xzit.springbootninetestproject.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.entity
 * @author= cenMengYuan
 * @date=2025/9/11
 * @Version=1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MsgResult {
    private boolean success;
    private Object message;
}
