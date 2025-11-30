package com.xzit.springbootninetestproject.interceptor;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.xzit.springbootninetestproject.tools.JwtTokenUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.interceptor
 * @author= cenMengYuan
 * @date=2025/9/9
 * @Version=1.0
 */
@Component
public class AboutLoginInterceptor implements HandlerInterceptor {

    @Autowired
    @Qualifier("jwtTokenUtils")
    private JwtTokenUtils jwtTokenUtils;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //前端请求访问后端服务器需要先进行握手行为：“预检”,必须先将这个放行
        String method = request.getMethod();
        boolean options = method.equalsIgnoreCase("options");
        if (options) {
            return true;
        }
        //情况分析：1.前端是第一次进入有关登录的网站；
        //        2.前端不是第一次进入有关登录的网站，但是数字签名token失效
        //        3.前端不是第一次进入有关登录的网站，但是数字签名token有效
        //无论是上面那种情况都要进入有关登录的后端当中处理登录的事情
        return true;
    }
}
