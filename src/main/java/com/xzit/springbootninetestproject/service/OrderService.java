package com.xzit.springbootninetestproject.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xzit.springbootninetestproject.entity.Order;
import com.xzit.springbootninetestproject.entity.StudentInfo;

import java.util.List;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.service
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
public interface OrderService extends IService<Order> {

    /**
     * 查询订单列表，并自动转换状态码为状态值
     */
    List<Order> getOrderList();

}
