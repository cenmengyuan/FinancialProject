package com.xzit.springbootninetestproject.dao;

import com.xzit.springbootninetestproject.entity.FinancialProduct;

import java.math.BigDecimal;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.dao
 * @author= cenMengYuan
 * @date=2025/9/11
 * @Version=1.0
 */
public interface FinancialProductDao {

    /**
     * 使用悲观锁获取产品信息
     * @param productId
     * @return
     */
    FinancialProduct getProductWithLock(int productId);

    /**
     * 更新产品当前投资金额
     * @param productId
     * @param newAmount
     * @return
     */
    boolean updateProductCurrentAmount(int productId, BigDecimal newAmount);

    /**
     * 创建投资记录
     * @param userId
     * @param productId
     * @param amount
     * @return
     */
    boolean createInvestment(int userId, int productId, BigDecimal amount);

    /**
     * 更新产品状态
     * @param productId
     * @param status
     * @return
     */
    boolean updateProductStatus(int productId, String status);

}
