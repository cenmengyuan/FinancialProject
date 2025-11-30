package com.xzit.springbootninetestproject.dao;

import com.xzit.springbootninetestproject.entity.User;

import java.math.BigDecimal;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.dao
 * @author= cenMengYuan
 * @date=2025/9/11
 * @Version=1.0
 */
public interface UserDao {

    /**
     * 使用悲观锁获取用户信息（包括余额）
     * @param userId
     * @return
     */
    User getUserWithLock(int userId);

    /**
     * 更新用户余额
     * @param userId
     * @param newBalance
     * @return
     */
    boolean updateUserBalance(int userId, BigDecimal newBalance);

}
