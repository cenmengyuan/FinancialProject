package com.xzit.springbootninetestproject.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.DecimalMin;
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
public class InvestmentRequest {

    private Integer userId;
    private Integer productId;
    private BigDecimal amount;

}
