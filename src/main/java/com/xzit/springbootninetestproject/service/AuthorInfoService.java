package com.xzit.springbootninetestproject.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xzit.springbootninetestproject.entity.AuthorInfo;
import com.xzit.springbootninetestproject.entity.StudentInfo;
import com.xzit.springbootninetestproject.mapper.AuthorInfoMapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.service
 * @author= cenMengYuan
 * @date=2025/9/9
 * @Version=1.0
 */
public interface AuthorInfoService extends IService<AuthorInfo> {

    int myInsert(AuthorInfo authorInfo);

    AuthorInfo selectOneByUserNameAndPassWord(String userName, String passWord);

    AuthorInfo selectOneByUserName(String userName);

    int updateLastTimeById(int id, LocalDateTime lastTime);

}
