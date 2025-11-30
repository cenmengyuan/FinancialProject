package com.xzit.springbootninetestproject.dao.impl;

import com.xzit.springbootninetestproject.dao.FinancialProductDao;
import com.xzit.springbootninetestproject.entity.FinancialProduct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.dao.impl
 * @author= cenMengYuan
 * @date=2025/9/11
 * @Version=1.0
 */
@Repository
public class FinancialProductDaoImpl implements FinancialProductDao {

    private static final Logger log = LoggerFactory.getLogger(FinancialProductDaoImpl.class);

    @Autowired
    @Qualifier("jdbcTemplate")
    private JdbcTemplate jdbcTemplate;

    @Override
    public FinancialProduct getProductWithLock(int productId) {
        String sql = "SELECT * FROM financial_products WHERE id = ? FOR UPDATE";
        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(FinancialProduct.class), productId);
        } catch (Exception e) {
            log.error("--- 异常：{} ---",e.getMessage());
            return null;
        }
    }

    @Override
    public boolean updateProductCurrentAmount(int productId, BigDecimal newAmount) {
        String sql = "UPDATE financial_products SET current_amount = ? WHERE id = ?";
        return jdbcTemplate.update(sql, newAmount, productId) > 0;
    }

    @Override
    public boolean createInvestment(int userId, int productId, BigDecimal amount) {
        String sql = "INSERT INTO user_investments (user_id, product_id, amount,invest_time) VALUES (?, ?, ?,?)";
        return jdbcTemplate.update(sql, userId, productId, amount, LocalDateTime.now()) > 0;
    }

    @Override
    public boolean updateProductStatus(int productId, String status) {
        String sql = "UPDATE financial_products SET status = ? WHERE id = ?";
        return jdbcTemplate.update(sql, status, productId) > 0;
    }
}
