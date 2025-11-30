package com.xzit.springbootninetestproject.control;

import com.xzit.springbootninetestproject.entity.AuthorInfo;
import com.xzit.springbootninetestproject.exception.MsgTigException;
import com.xzit.springbootninetestproject.service.AuthorInfoService;
import com.xzit.springbootninetestproject.tools.JwtTokenUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cglib.core.Local;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.control
 * @author= cenMengYuan
 * @date=2025/9/9
 * @Version=1.0
 */
@RestController
@RequestMapping(value = "/author")
public class AuthorController {

    private static final Logger log = LoggerFactory.getLogger(AuthorController.class);

    @Autowired
    @Qualifier("authorInfoServiceImpl")
    private AuthorInfoService authorInfoService;

    @Autowired
    @Qualifier("jwtTokenUtils")
    private JwtTokenUtils jwtTokenUtils;

    /**
     * 该接口是为了完成注册用户的账号和密码
     *
     * @param authorInfo
     * @return
     */
    @PostMapping(value = "/register",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public Object registerInfo(@RequestBody AuthorInfo authorInfo) {
        log.info("--- 接收来自前端传来的 authorInfo 信息: {} ---", authorInfo);
        //下面完成用户的账号和密码的插入
        Map<String, Object> map = new HashMap<>();
        int insertVal = authorInfoService.myInsert(authorInfo);
        if (insertVal != 0) {
            log.info("-- 插入成功 --");
            map.put("message", "注册成功");
            map.put("success",true);
            return map;
        } else {
            log.error("-- 插入失败 --");
            throw new MsgTigException("注册失败");
        }
    }

    /**
     * 该接口是为了完成用户的账号和密码的登录
     *
     * @param authorInfo
     * @return
     */
    @PostMapping(value = "/login",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public Object loginInfo(@RequestBody AuthorInfo authorInfo) {
        log.info("--- 接收来自前端传来的 authorInfo 信息: {} ---", authorInfo);
        AuthorInfo isRealUser = authorInfoService.selectOneByUserNameAndPassWord(authorInfo.getUserName(),authorInfo.getPassWord());
        if (isRealUser == null) {
            log.info("--- 账号或密码不正确 ---");
            throw new MsgTigException("账号或密码不正确");
        } else {
            //更新用户的登录时间
            LocalDateTime lastTime = LocalDateTime.now();
            int updateLastTime = authorInfoService.updateLastTimeById(isRealUser.getId(),lastTime);
            if (updateLastTime == 0) {
                log.info("--- 失败-更新用户的登录时间 ---");
            }
            log.info("--- 成功-更新用户的登录时间 ---");
            Map<String, Object> map = new HashMap<>();
            String token = jwtTokenUtils.generateToken(isRealUser.getUserName(), new HashMap<>());
            map.put("access_token", token);
            map.put("success", true);
            log.info("--- 方法是否执行成功success: {} ; 数字签名access_token: {}  ---", true, token);
            return map;
        }
    }

}
