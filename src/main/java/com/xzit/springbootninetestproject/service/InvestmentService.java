package com.xzit.springbootninetestproject.service;

import com.xzit.springbootninetestproject.entity.MsgResult;

import java.math.BigDecimal;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.service
 * @author= cenMengYuan
 * @date=2025/9/11
 * @Version=1.0
 */
public interface InvestmentService {

    /**
     * 该方法根据用户ID、产品ID、以及投资金额实现用户扣除自身平台金额对特定的理财产品进行投资行为
     * @param userId
     * @param productId
     * @param amount
     * @return
     */
    MsgResult invest(int userId, int productId, BigDecimal amount);

}
