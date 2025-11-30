package com.xzit.springbootninetestproject.dao.impl;

import com.xzit.springbootninetestproject.dao.SaleOrderDao;
import com.xzit.springbootninetestproject.entity.SaleOrder;
import com.xzit.springbootninetestproject.tools.TableNameResolver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.dao.impl
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@Repository
public class SaleOrderDaoImpl implements SaleOrderDao {


    @Autowired
    @Qualifier("jdbcTemplate")
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private TableNameResolver tableNameResolver;

    /**
     * 插入订单
     * @return
     */
    @Override
    public int insert(SaleOrder order) {
        //1. 根据订单对象中的时间得到实际应该插入的真实表
        String tableName = tableNameResolver.getTableName("sale_orders", order.getOrderDate());

        //2. sql语句
        String sql = "INSERT INTO " + tableName + " (order_number, customer_id, order_date, total_amount, status) " +
                "VALUES (?, ?, ?, ?, ?)";

        //3. 插入方法
        int insertVal = jdbcTemplate.update(sql,
                order.getOrderNumber(),
                order.getCustomerId(),
                order.getOrderDate(),
                order.getTotalAmount(),
                order.getStatus());

        return insertVal;
    }

    /**
     * 根据ID和日期查询订单
     */
    @Override
    public SaleOrder findByIdAndDate(Long id, LocalDateTime orderDate) {
        //1. 根据参数提供的时间得到实际应该插入的真实表
        String tableName = tableNameResolver.getTableName("sale_orders", orderDate);

        //2. sql语句
        String sql = "SELECT * FROM " + tableName + " WHERE id = ?";

        try {
            //3. 执行sql语句，因为SaleOrder类中是静态表名，而实际执行的sql是动态表名，因此需要使用下面的方案
            SaleOrder queryForObject = jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
                SaleOrder order = new SaleOrder();
                order.setId(rs.getLong("id"));
                order.setOrderNumber(rs.getString("order_number"));
                order.setCustomerId(rs.getLong("customer_id"));
                order.setOrderDate(rs.getObject("order_date", LocalDateTime.class));
                order.setTotalAmount(rs.getBigDecimal("total_amount"));
                order.setStatus(rs.getString("status"));
                return order;
            }, id);
            return queryForObject;
        } catch (Exception e) {
            return null; // 找不到记录时返回null
        }
    }

    /**
     * 查询某客户的所有订单（简单实现，仅查询指定年份的表）
     */
    @Override
    public List<SaleOrder> findByCustomerId(Long customerId, int year) {
        //1. 根据参数提供的时间得到实际应该插入的真实表
        String tableName = "sale_orders_" + year;

        //2. sql语句
        String sql = "SELECT * FROM " + tableName + " WHERE customer_id = ? ORDER BY order_date DESC";

        //3. 执行sql语句，因为SaleOrder类中是静态表名，而实际执行的sql是动态表名，因此需要使用下面的方案
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            SaleOrder order = new SaleOrder();
            order.setId(rs.getLong("id"));
            order.setOrderNumber(rs.getString("order_number"));
            order.setCustomerId(rs.getLong("customer_id"));
            order.setOrderDate(rs.getObject("order_date", LocalDateTime.class));
            order.setTotalAmount(rs.getBigDecimal("total_amount"));
            order.setStatus(rs.getString("status"));
            return order;
        }, customerId);
    }
}
