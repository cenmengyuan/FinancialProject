package com.xzit.springbootninetestproject.config;

import com.xzit.springbootninetestproject.interceptor.AboutLoginInterceptor;
import com.xzit.springbootninetestproject.interceptor.AuthorContextInterceptor;
import com.xzit.springbootninetestproject.interceptor.IsNotAboutLoginInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.config
 * @author= cenMengYuan
 * @date=2025/9/9
 * @Version=1.0
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Resource
    private AboutLoginInterceptor aboutLoginInterceptor;

    @Resource
    private IsNotAboutLoginInterceptor isNotAboutLoginInterceptor;

    @Resource
    private AuthorContextInterceptor authorContextInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        aboutLoginIntercept(registry);
        isNotAboutLoginIntercept(registry);
        authorContextIntercept(registry);
    }


    /**
     * 这是第一个拦截器：对有关登录操作的请求进行拦截，完成有关登录的操作
     * @param registry
     */
    private void aboutLoginIntercept(InterceptorRegistry registry) {
        List<String> list = new ArrayList<>();
        list.add("/author/register");
        list.add("/author/login");
        registry.addInterceptor(aboutLoginInterceptor).addPathPatterns(list).order(1);
    }

    /**
     * 这是第二个拦截器：对所有不是有关登录操作的请求进行拦截，判断请求是否存在数字签名：
     * 判断情况：没有数字签名，打回去重新登录
     *          有数字签名，但是失效，还是打回去重新登录
     *          有数字签名，有效，放行
     * @param registry
     */
    private void isNotAboutLoginIntercept(InterceptorRegistry registry) {
        List<String> list = new ArrayList<>();
        list.add("/author/register");
        list.add("/author/login");
        registry.addInterceptor(isNotAboutLoginInterceptor).excludePathPatterns(list).order(2);
    }

    /**
     * 这是第三个拦截器：对所有不是有关登录操作的请求进行拦截，请求签名有效后:
     * 生成请求ID，以及从token数字签名中解析查询得到用户信息，将这两个存放到用户上下文语境中
     * 便于: 1.用户信息上下文传递
     *      2.全链路跟踪和日志
     * @param registry
     */
    private void authorContextIntercept(InterceptorRegistry registry) {
        List<String> list = new ArrayList<>();
        list.add("/author/register");
        list.add("/author/login");
        registry.addInterceptor(authorContextInterceptor).excludePathPatterns(list).order(3);
    }

}
