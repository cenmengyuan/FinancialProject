package com.xzit.springbootninetestproject.exception;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.exception
 * @author= cenMengYuan
 * @date=2025/9/9
 * @Version=1.0
 */
public class MsgTigException extends RuntimeException {

    public MsgTigException(){

    }

    public MsgTigException(String info){
        super(info);
    }

}
