package com.xzit.springbootninetestproject.tools;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.tools
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@Component
public class TableNameResolver {

    public String getTableName(String baseName, LocalDateTime date) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null for table routing");
        }
        int year = date.getYear();
        return baseName + "_" + year;
    }
}
