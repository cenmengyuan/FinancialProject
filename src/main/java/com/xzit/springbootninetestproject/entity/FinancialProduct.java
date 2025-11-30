package com.xzit.springbootninetestproject.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.entity
 * @author= cenMengYuan
 * @date=2025/9/11
 * @Version=1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "financial_products")
public class FinancialProduct implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;
    private String name;
    private BigDecimal totalAmount;
    private BigDecimal currentAmount;
    private BigDecimal annualRate;
    private BigDecimal monthlyRate;
    private BigDecimal quarterlyRate;
    private String status;
}
