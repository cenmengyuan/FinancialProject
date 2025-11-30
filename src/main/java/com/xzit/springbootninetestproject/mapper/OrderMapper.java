package com.xzit.springbootninetestproject.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xzit.springbootninetestproject.entity.Order;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.mapper
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@Mapper
public interface OrderMapper extends BaseMapper<Order> {

    /**
     * 该方法查询erp_order表中所有数据
     * @return
     */
    List<Order> selectListInOrder();

}
