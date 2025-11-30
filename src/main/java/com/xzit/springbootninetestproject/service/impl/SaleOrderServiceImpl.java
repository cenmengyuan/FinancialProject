package com.xzit.springbootninetestproject.service.impl;

import com.xzit.springbootninetestproject.dao.SaleOrderDao;
import com.xzit.springbootninetestproject.entity.SaleOrder;
import com.xzit.springbootninetestproject.service.SaleOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.service.impl
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@Service
public class SaleOrderServiceImpl implements SaleOrderService {


    @Autowired
    private SaleOrderDao saleOrderDaoImpl;

    /**
     * 创建订单
     */
    @Override
    public Integer createOrder(SaleOrder order) {
        // 这里可以添加业务逻辑，如验证、计算等
        if (order.getOrderDate() == null) {
            order.setOrderDate(LocalDateTime.now());
        }

        return saleOrderDaoImpl.insert(order);
    }

    /**
     * 根据ID和日期查询订单
     */
    @Override
    public SaleOrder getOrder(Long id, LocalDateTime orderDate) {
        SaleOrder order = saleOrderDaoImpl.findByIdAndDate(id, orderDate);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        return order;
    }

    /**
     * 获取客户的订单列表
     */
    @Override
    public List<SaleOrder> getCustomerOrders(Long customerId, int year) {
        return saleOrderDaoImpl.findByCustomerId(customerId, year);
    }
}
