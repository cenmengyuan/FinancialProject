package com.xzit.springbootninetestproject.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xzit.springbootninetestproject.entity.Order;
import com.xzit.springbootninetestproject.entity.StudentInfo;
import com.xzit.springbootninetestproject.mapper.OrderMapper;
import com.xzit.springbootninetestproject.service.DictService;
import com.xzit.springbootninetestproject.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.service.impl
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@Service
public class OrderServiceImpl
        extends ServiceImpl<OrderMapper, Order>
        implements OrderService {


    @Autowired
    private OrderMapper orderMapper;

    // 注入我们之前写的DictService
    @Autowired
    private DictService dictService;

    /**
     * 查询订单列表，并自动转换状态码为状态值
     */
    @Override
    public List<Order> getOrderList() {
        //1. 从数据库查询订单列表
        List<Order> orders = orderMapper.selectListInOrder();

        //2. 根据order对象数据中的字典字段和字典编码，通过缓存字典，找到相应的字典值，补充订单集合
        for (Order order : orders) {
            String statusValue = dictService.getDictValue("erp_order_status", order.getStatus());
            String paymentStatusValue = dictService.getDictValue("erp_order_payment-status", order.getPaymentStatus());
            order.setStatusValue(statusValue);
            order.setPaymentStatusValue(paymentStatusValue);
        }

        //3. 返回修饰后的订单集合
        return orders;
    }

}
