package com.xzit.springbootninetestproject.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xzit.springbootninetestproject.entity.Supplier;
import org.apache.ibatis.annotations.Mapper;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.mapper
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@Mapper
public interface SupplierMapper extends BaseMapper<Supplier> {

    // 得益于继承 BaseMapper，基础的 insert, deleteById, updateById, selectById 方法都已具备。
    // updateById 方法默认已经实现了乐观锁逻辑！

}
