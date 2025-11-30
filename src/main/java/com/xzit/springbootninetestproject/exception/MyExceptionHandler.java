package com.xzit.springbootninetestproject.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.exception
 * @author= cenMengYuan
 * @date=2025/9/9
 * @Version=1.0
 */
@RestControllerAdvice
public class MyExceptionHandler {

    /**
     * 该方法接收这类：MsgTigException 抛出的异常,进行处理
     */
    @ExceptionHandler(MsgTigException.class)
    public Map getHandlerMsgTigException(Exception e){
        Map<String , Object> map = new HashMap<>();
        map.put("success",false);
        map.put("tigInfo",e.getMessage());
        System.err.println(e.getMessage());
        return map;
    }

}
