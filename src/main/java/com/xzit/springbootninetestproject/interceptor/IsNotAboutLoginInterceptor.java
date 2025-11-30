package com.xzit.springbootninetestproject.interceptor;

import com.alibaba.fastjson.JSONObject;
import com.xzit.springbootninetestproject.tools.JwtTokenUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.interceptor
 * @author= cenMengYuan
 * @date=2025/9/9
 * @Version=1.0
 */
@Component
@Slf4j
public class IsNotAboutLoginInterceptor implements HandlerInterceptor {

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

        //第一种情况：第一次进入该网页且没有登录直接跳转其他请求，请求头中没有携带数字签名
        //解决方式：给出提升信息打回去登录
        String token = request.getHeader("Authorization");
        boolean isNull = token == null ? true : false;
        if (isNull) {
            log.error("--- 数字签名不存在: token:{} ---", token);
            errorOperatorMethod(request, response, handler);
            return false;
        } else {
            //去掉'Bearer '
            String realToken = token.substring(7);
            if (realToken == "") {
                log.error("--- 数字签名不存在: token:{} ---", realToken);
                errorOperatorMethod(request, response, handler);
                return false;
            }
        }

        //第二种情况：不是第一次进入该网页之前登录过，但是请求头中携带有数字签名
        //签名情况：签名失效; 签名有效
        String token2 = request.getHeader("Authorization");
        //去掉'Bearer '
        String realToken = token2.substring(7);
        boolean expired = jwtTokenUtils.isTokenExpired(realToken);
        if (expired) {
            //签名失效：给出提升信息打回去登录
            log.error("--- 数字签名失效: token:{} ---", realToken);
            errorOperatorMethod(request, response, handler);
            return false;
        } else {
            //签名有效，放行
            log.info("--- 数字签名有效: token:{} ---", realToken);
            return true;
        }
    }

    private void errorOperatorMethod(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {
        Map<String, Object> map = new HashMap<>();
        map.put("success", false);
        map.put("tigInfo", "请先登录");
        String resJsonString = JSONObject.toJSONString(map);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(resJsonString);
    }

}
