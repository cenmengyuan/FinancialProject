package com.xzit.springbootninetestproject.control;

import com.xzit.springbootninetestproject.entity.SaleOrder;
import com.xzit.springbootninetestproject.service.SaleOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.control
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@RestController
@RequestMapping("/api/saleOrders")
public class SaleOrderController {

    @Autowired
    private SaleOrderService saleOrderServiceImpl;

    /**
     * 创建订单接口
     */
    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody SaleOrder order) {
        try {
            Integer resultId = saleOrderServiceImpl.createOrder(order);
            return ResponseEntity.ok().body("{\"id\": " + resultId + ", \"message\": \"订单创建成功\"}");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }

    /**
     * 查询订单接口
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getOrder(
            @PathVariable Long id,
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime date) {

        try {
            SaleOrder order = saleOrderServiceImpl.getOrder(id, date);
            return ResponseEntity.ok(order);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * 查询客户订单接口
     */
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<?> getCustomerOrders(
            @PathVariable Long customerId,
            @RequestParam(value = "year", defaultValue = "2024") int year) {

        try {
            List<SaleOrder> orders = saleOrderServiceImpl.getCustomerOrders(customerId, year);
            return ResponseEntity.ok(orders);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }

}
