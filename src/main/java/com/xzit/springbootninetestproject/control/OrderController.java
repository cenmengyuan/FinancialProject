package com.xzit.springbootninetestproject.control;

import com.xzit.springbootninetestproject.entity.Order;
import com.xzit.springbootninetestproject.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.control
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping(value = "/listOrders")
    public ResponseEntity<List<Order>> listOrders() {
        List<Order> orders = orderService.getOrderList();
        return ResponseEntity.ok(orders);
    }

}
