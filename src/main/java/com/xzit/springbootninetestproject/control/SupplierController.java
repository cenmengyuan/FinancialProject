package com.xzit.springbootninetestproject.control;

import com.xzit.springbootninetestproject.entity.MsgResult;
import com.xzit.springbootninetestproject.entity.Supplier;
import com.xzit.springbootninetestproject.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.control
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@RestController
@RequestMapping("/api/supplier")
public class SupplierController {

    @Autowired
    private SupplierService supplierServiceImpl;

    /**
     * 根据ID获取供应商详情
     */
    @GetMapping("/{id}")
    public Object getSupplier(@PathVariable Long id) {
        Supplier supplier = supplierServiceImpl.getById(id);
        if (supplier == null) {
            return new MsgResult(false, "供应商不存在");
        }
        return new MsgResult(true, supplier);
    }

    /**
     * 更新供应商信息
     * 关键：前端需要将之前获取的 version 传回来！
     */
    @PutMapping
    public Object updateSupplier(@RequestBody Supplier supplier) {
        try {
            supplierServiceImpl.updateSupplier(supplier);
            return new MsgResult(true, "更新成功");
        } catch (Exception e) {
            // 捕获乐观锁更新失败抛出的异常
            return new MsgResult(false, e.getMessage()); // 返回"供应商信息已被他人修改，请刷新后重试"
        }
    }

}
