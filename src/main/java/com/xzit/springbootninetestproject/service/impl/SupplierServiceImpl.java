package com.xzit.springbootninetestproject.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xzit.springbootninetestproject.entity.Supplier;
import com.xzit.springbootninetestproject.mapper.SupplierMapper;
import com.xzit.springbootninetestproject.service.SupplierService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.service.impl
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@Service
public class SupplierServiceImpl
        extends ServiceImpl<SupplierMapper, Supplier>
        implements SupplierService {

    /**
     * 更新供应商信息
     * 这是一个示范方法，实际上直接调用 MyBatis-Plus 的 updateById 即可
     *
     * @param supplier 供应商实体（必须包含id和最新的version）
     * @return 更新是否成功
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public boolean updateSupplier(Supplier supplier) {
        // 这里的 updateById 方法已经内置了乐观锁逻辑：
        // UPDATE supplier SET name=?, contact_person=?, ..., version=?+1
        // WHERE id=? AND version=?
        boolean isSuccess = updateById(supplier);
        if (!isSuccess) {
            // 更新失败，抛出运行时异常，事务回滚
            throw new RuntimeException("供应商信息已被他人修改，请刷新后重试");
        }
        return true;
    }
}
