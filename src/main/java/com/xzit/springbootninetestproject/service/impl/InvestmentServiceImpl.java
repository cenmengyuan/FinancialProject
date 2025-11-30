package com.xzit.springbootninetestproject.service.impl;

import com.xzit.springbootninetestproject.dao.FinancialProductDao;
import com.xzit.springbootninetestproject.dao.UserDao;
import com.xzit.springbootninetestproject.entity.FinancialProduct;
import com.xzit.springbootninetestproject.entity.MsgResult;
import com.xzit.springbootninetestproject.entity.User;
import com.xzit.springbootninetestproject.service.InvestmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.math.BigDecimal;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.service.impl
 * @author= cenMengYuan
 * @date=2025/9/11
 * @Version=1.0
 */
@Service
public class InvestmentServiceImpl implements InvestmentService {

    @Autowired
    @Qualifier("userDaoImpl")
    private UserDao userDaoImpl;

    @Autowired
    @Qualifier("financialProductDaoImpl")
    private FinancialProductDao financialProductDaoImpl;

    @Override
    @Transactional(isolation = Isolation.READ_COMMITTED, timeout = 20)
    public MsgResult invest(int userId, int productId, BigDecimal amount) {
        try {
            // 1. 锁定用户记录，检查余额是否足够
            User user = userDaoImpl.getUserWithLock(userId);
            if (user == null) {
                return new MsgResult(false, "用户不存在");
            }
            if (user.getBalance().compareTo(amount) < 0) {
                return new MsgResult(false, "余额不足");
            }

            // 2. 锁定产品记录，检查是否可投资
            FinancialProduct product = financialProductDaoImpl.getProductWithLock(productId);
            if (product == null) {
                return new MsgResult(false, "产品不存在");
            }
            if (!"OPEN".equals(product.getStatus())) {
                return new MsgResult(false, "产品已关闭投资");
            }
            BigDecimal remainingAmount = product.getTotalAmount().subtract(product.getCurrentAmount());
            if (remainingAmount.compareTo(amount) < 0) {
                return new MsgResult(false, "投资金额超过产品剩余额度");
            }

            // 3. 执行投资操作
            // 3.1 更新用户余额
            BigDecimal newUserBalance = user.getBalance().subtract(amount);
            userDaoImpl.updateUserBalance(userId, newUserBalance);
            // 3.2 更新产品当前投资金额
            BigDecimal newProductAmount = product.getCurrentAmount().add(amount);
            financialProductDaoImpl.updateProductCurrentAmount(productId, newProductAmount);
            // 3.3 创建投资记录
            financialProductDaoImpl.createInvestment(userId, productId, amount);
            // 4. 检查产品是否已满额，如果是则关闭投资
            if (newProductAmount.compareTo(product.getTotalAmount()) >= 0) {
                financialProductDaoImpl.updateProductStatus(productId, "CLOSED");
            }

            return new MsgResult(true, "投资成功");
        } catch (Exception e) {
            // 系统异常，自动回滚（@Transactional默认对RuntimeException回滚）
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return new MsgResult(false, "系统错误，投资失败: " + e.getMessage());
        }
    }
}
