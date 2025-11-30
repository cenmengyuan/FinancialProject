package com.xzit.springbootninetestproject.control;

import com.xzit.springbootninetestproject.entity.InvestmentRequest;
import com.xzit.springbootninetestproject.service.InvestmentService;
import com.xzit.springbootninetestproject.tools.AuthorContextHolder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.control
 * @author= cenMengYuan
 * @date=2025/9/11
 * @Version=1.0
 */
@RestController
@RequestMapping("/investment")
public class InvestmentController {

    private static final Logger log = LoggerFactory.getLogger(StudentController.class);

    @Autowired
    @Qualifier("investmentServiceImpl")
    private InvestmentService investmentServiceImpl;

    @PostMapping("/invest")
    public Object invest(@RequestBody InvestmentRequest request) {
        log.info("--- 【tranceID为: {}】info接收来自前端传来的 InvestmentRequest信息: {} ---", AuthorContextHolder.getRequestTranceId(), request);
        return investmentServiceImpl.invest(
                request.getUserId(),
                request.getProductId(),
                request.getAmount()
        );
    }

}
