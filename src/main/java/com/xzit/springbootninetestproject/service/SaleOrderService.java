package com.xzit.springbootninetestproject.service;

import com.xzit.springbootninetestproject.entity.SaleOrder;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.service
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
public interface SaleOrderService {

    /**
     * 创建订单
     */
    Integer createOrder(SaleOrder order);

    /**
     * 根据ID和日期查询订单
     */
    SaleOrder getOrder(Long id, LocalDateTime orderDate);

    /**
     * 获取客户的订单列表
     */
    List<SaleOrder> getCustomerOrders(Long customerId, int year);
}
