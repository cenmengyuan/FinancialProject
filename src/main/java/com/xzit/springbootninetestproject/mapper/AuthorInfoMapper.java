package com.xzit.springbootninetestproject.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xzit.springbootninetestproject.entity.AuthorInfo;
import com.xzit.springbootninetestproject.entity.StudentInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import sun.security.util.AuthResources;

import java.time.LocalDateTime;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.mapper
 * @author= cenMengYuan
 * @date=2025/9/9
 * @Version=1.0
 */
@Mapper
public interface AuthorInfoMapper extends BaseMapper<AuthorInfo> {

    int myInsert(AuthorInfo authorInfo);

    AuthorInfo selectOneByUserNameAndPassWord(@Param("userName") String userName, @Param("passWord") String passWord);

    AuthorInfo selectOneByUserName(String userName);

    int updateLastTimeById(@Param("id") int id, @Param("lastTime") LocalDateTime lastTime);
}
