package com.xzit.springbootninetestproject.interceptor;

import com.xzit.springbootninetestproject.entity.AuthorInfo;
import com.xzit.springbootninetestproject.service.AuthorInfoService;
import com.xzit.springbootninetestproject.tools.AuthorContextHolder;
import com.xzit.springbootninetestproject.tools.JwtTokenUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.UUID;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.interceptor
 * @author= cenMengYuan
 * @date=2025/9/9
 * @Version=1.0
 */
@Component
@Slf4j
public class AuthorContextInterceptor implements HandlerInterceptor {

    @Autowired
    @Qualifier("jwtTokenUtils")
    private JwtTokenUtils jwtTokenUtils;

    @Autowired
    @Qualifier("authorInfoServiceImpl")
    private AuthorInfoService authorInfoService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //前端请求访问后端服务器需要先进行握手行为：“预检”,必须先将这个放行
        String method = request.getMethod();
        boolean options = method.equalsIgnoreCase("options");
        if (options) {
            return true;
        }

        //这里设置生成请求的唯一ID，然后存放到用户上下文语境中
        String requestId = UUID.randomUUID().toString();
        AuthorContextHolder.setRequestTranceId(requestId);

        //从请求中获取用户信息（实际项目中可能从Token或Session中获取）,这里我的项目就是通过token获取的
        //然后将用户信息存放到用户上下文语境中
        String token = request.getHeader("Authorization");
        //去掉'Bearer '
        String realToken = token.substring(7);
        String userNameFromToken = jwtTokenUtils.getUserNameFromToken(realToken);
        AuthorInfo authorInfo = authorInfoService.selectOneByUserName(userNameFromToken);
        if (authorInfo != null) {
            AuthorContextHolder.setCurrentAuthor(authorInfo);
            log.info("Set user context for request {}: {}", requestId, authorInfo);
        }

        //然后放行
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        //确保在请求结束后清除ThreadLocal，防止内存泄漏
        AuthorContextHolder.clear();
        log.info("Cleared user context for request {}", AuthorContextHolder.getRequestTranceId());
    }
}
