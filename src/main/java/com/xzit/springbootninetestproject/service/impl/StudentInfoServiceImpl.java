package com.xzit.springbootninetestproject.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xzit.springbootninetestproject.entity.StudentInfo;
import com.xzit.springbootninetestproject.mapper.StudentInfoMapper;
import com.xzit.springbootninetestproject.service.StudentInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
@project=SpringBootNineTestProject
@package=com.xzit.springbootninetestproject.service.impl
@author= cenMengYuan
@date=2025/9/9
@Version=1.0
 */
@Service
public class StudentInfoServiceImpl
        extends ServiceImpl<StudentInfoMapper, StudentInfo>
        implements StudentInfoService {

    @Autowired
    @Qualifier("studentInfoMapper")
    private StudentInfoMapper studentInfoMapper;

    @Override
    public int myInsert(StudentInfo studentInfo) {
        return studentInfoMapper.myInsert(studentInfo);
    }

    @Override
    public int myDeleteById(int stuId) {
        return studentInfoMapper.myDeleteById(stuId);
    }

    @Override
    public int myUpdateByInfo(StudentInfo studentInfo) {
        return studentInfoMapper.myUpdateByInfo(studentInfo);
    }

    @Override
    @Transactional(isolation = Isolation.REPEATABLE_READ)
    public List<StudentInfo> mySelectByInfo(StudentInfo studentInfo) {
        return studentInfoMapper.mySelectByInfo(studentInfo);
    }

    @Override
    @Scheduled(cron = "35 * * * * ? ")//从10点12开始
    public void testScheduledMethods() {
        System.out.println("开始凌晨两点执行方法楼……");
    }

    @Override
    @Async("taskExecutor")
    public void testEmailByAsync(String to, String subject, String content) {
        // 模拟发生邮箱的耗时操作
        try {
            System.out.println("睡觉前线程：" + Thread.currentThread().getName() + ",将邮件发送给：" + to + ",主题是：" + subject + ",内容是：" + content);
            // 模拟业务耗时5秒钟
            Thread.sleep(5000);
            System.out.println("睡觉后线程：" + Thread.currentThread().getName() + ",将邮件发送给：" + to + ",主题是：" + subject + ",内容是：" + content);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
