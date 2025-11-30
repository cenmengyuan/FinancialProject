package com.xzit.springbootninetestproject.dao.impl;

import com.xzit.springbootninetestproject.dao.UserDao;
import com.xzit.springbootninetestproject.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.dao.impl
 * @author= cenMengYuan
 * @date=2025/9/11
 * @Version=1.0
 */
@Repository
public class UserDaoImpl implements UserDao {

    private static final Logger log = LoggerFactory.getLogger(FinancialProductDaoImpl.class);

    @Autowired
    @Qualifier("jdbcTemplate")
    private JdbcTemplate jdbcTemplate;

    @Override
    public User getUserWithLock(int userId) {
        String sql = "SELECT * FROM users WHERE id = ? FOR UPDATE";

        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(User.class), userId);
        } catch (Exception e) {
            log.error("--- 异常：{} ---",e.getMessage());
            return null;
        }
    }

    @Override
    public boolean updateUserBalance(int userId, BigDecimal newBalance) {
        String sql = "UPDATE users SET balance = ? WHERE id = ?";
        return jdbcTemplate.update(sql, newBalance, userId) > 0;
    }
}
