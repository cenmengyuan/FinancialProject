package com.xzit.springbootninetestproject.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xzit.springbootninetestproject.entity.AuthorInfo;
import com.xzit.springbootninetestproject.entity.StudentInfo;
import com.xzit.springbootninetestproject.mapper.AuthorInfoMapper;
import com.xzit.springbootninetestproject.mapper.StudentInfoMapper;
import com.xzit.springbootninetestproject.service.AuthorInfoService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.service.impl
 * @author= cenMengYuan
 * @date=2025/9/9
 * @Version=1.0
 */
@Service
public class AuthorInfoServiceImpl
        extends ServiceImpl<AuthorInfoMapper, AuthorInfo>
        implements AuthorInfoService {

    @Autowired
    @Qualifier("myTaskExecutor")
    private Executor myTaskExecutor;

    @Autowired
    @Qualifier("authorInfoMapper")
    private AuthorInfoMapper authorInfoMapper;

    @Override
    public int myInsert(AuthorInfo authorInfo) {
        return authorInfoMapper.myInsert(authorInfo);
    }

    @Override
    public AuthorInfo selectOneByUserNameAndPassWord(String userName, String passWord) {
        return authorInfoMapper.selectOneByUserNameAndPassWord(userName, passWord);
    }

    @Override
    public AuthorInfo selectOneByUserName(String userName) {
        return authorInfoMapper.selectOneByUserName(userName);
    }

    @Override
    public int updateLastTimeById(int id, LocalDateTime lastTime) {
        return authorInfoMapper.updateLastTimeById(id,lastTime);
    }
}
