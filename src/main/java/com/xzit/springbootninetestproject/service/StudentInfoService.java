package com.xzit.springbootninetestproject.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xzit.springbootninetestproject.entity.StudentInfo;

import java.util.List;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.service
 * @author= cenMengYuan
 * @date=2025/9/9
 * @Version=1.0
 */
public interface StudentInfoService extends IService<StudentInfo> {

    int myInsert(StudentInfo studentInfo);

    int myDeleteById(int stuId);

    int myUpdateByInfo(StudentInfo studentInfo);

    List<StudentInfo> mySelectByInfo(StudentInfo studentInfo);

    void testScheduledMethods();

    void testEmailByAsync(String to,String subject ,String content);

}
