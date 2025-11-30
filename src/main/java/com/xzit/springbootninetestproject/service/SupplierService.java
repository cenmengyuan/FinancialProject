package com.xzit.springbootninetestproject.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xzit.springbootninetestproject.entity.Supplier;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.service
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
public interface SupplierService extends IService<Supplier> {

    // 可以定义一些复杂业务方法，这里基础CRUD已由IService提供

    /**
     * 更新供应商信息
     * 这是一个示范方法，实际上直接调用 MyBatis-Plus 的 updateById 即可
     * @param supplier 供应商实体（必须包含id和最新的version）
     * @return 更新是否成功
     */
    boolean updateSupplier(Supplier supplier);
}
