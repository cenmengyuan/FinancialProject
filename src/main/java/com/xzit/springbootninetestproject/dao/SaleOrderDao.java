package com.xzit.springbootninetestproject.dao;

import com.xzit.springbootninetestproject.entity.SaleOrder;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.dao
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
public interface SaleOrderDao {

    /**
     * 插入订单
     * @return
     */
    int insert(SaleOrder order);

    /**
     * 根据ID和日期查询订单
     */
    SaleOrder findByIdAndDate(Long id, LocalDateTime orderDate);

    /**
     * 查询某客户的所有订单（简单实现，仅查询指定年份的表）
     */
    List<SaleOrder> findByCustomerId(Long customerId, int year);

}
