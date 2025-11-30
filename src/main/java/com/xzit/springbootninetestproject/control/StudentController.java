package com.xzit.springbootninetestproject.control;

import com.xzit.springbootninetestproject.entity.StudentInfo;
import com.xzit.springbootninetestproject.exception.MsgTigException;
import com.xzit.springbootninetestproject.service.StudentInfoService;
import com.xzit.springbootninetestproject.tools.AuthorContextHolder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.control
 * @author= cenMengYuan
 * @date=2025/9/9
 * @Version=1.0
 */
@RestController
@RequestMapping(value = "/student")
public class StudentController {

    private static final Logger log = LoggerFactory.getLogger(StudentController.class);

    @Autowired
    @Qualifier("studentInfoServiceImpl")
    private StudentInfoService studentInfoService;

    @Autowired
    @Qualifier("jdbcTemplate")
    private JdbcTemplate jdbcTemplate;

    @PostMapping(value = "/insert",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public Object insertMethod(@RequestBody StudentInfo studentInfo) {
        Map<String,Object> map = new HashMap<>();
        log.info("--- 【tranceID为: {}】info接收来自前端传来的 studentInfo信息: {} ---", AuthorContextHolder.getRequestTranceId(), studentInfo);
        int insertVal = studentInfoService.myInsert(studentInfo);
        if (insertVal != 0) {
            log.info("-- 【tranceID为: {}】插入成功 --", AuthorContextHolder.getRequestTranceId());
            map.put("message", "插入成功");
            map.put("success",true);
            return map;
        } else {
            log.error("-- 【tranceID为: {}】插入失败 --", AuthorContextHolder.getRequestTranceId());
            throw new MsgTigException("插入失败");
        }
    }

    @GetMapping(value = "/delete",
            produces = MediaType.TEXT_PLAIN_VALUE)
    public String deleteMethod(@RequestParam int id) {
        log.info("--- 【tranceID为: {}】info接收来自前端传来的 id信息: {} ---", AuthorContextHolder.getRequestTranceId(), id);
        int deleteVal = studentInfoService.myDeleteById(id);
        if (deleteVal != 0) {
            log.info("-- 【tranceID为: {}】删除成功 --",AuthorContextHolder.getRequestTranceId());
            return "删除成功";
        }
        log.error("-- 【tranceID为: {}】删除失败 --",AuthorContextHolder.getRequestTranceId());
        return "删除失败";
    }

    @PostMapping(value = "/update",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.TEXT_PLAIN_VALUE)
    public String updateMethod(@RequestBody StudentInfo studentInfo) {
        log.info("--- 【tranceID为: {}】info接收来自前端传来的 studentInfo信息: {} ---", AuthorContextHolder.getRequestTranceId(),studentInfo);
        int updateVal = studentInfoService.myUpdateByInfo(studentInfo);
        if (updateVal != 0) {
            log.info("-- 【tranceID为: {}】更新成功 --",AuthorContextHolder.getRequestTranceId());
            return "更新成功";
        }
        log.error("-- 【tranceID为: {}】更新失败 --",AuthorContextHolder.getRequestTranceId());
        return "更新失败";
    }

    @PostMapping(value = "/select",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public Object selectMethod(@RequestBody StudentInfo studentInfo) {
        log.info("--- 【tranceID为: {}】info接收来自前端传来的 studentInfo信息: {} ---",AuthorContextHolder.getRequestTranceId(), studentInfo);
        Map<String, Object> map = new HashMap<>();
        List<StudentInfo> studentInfos = studentInfoService.mySelectByInfo(studentInfo);
        map.put("studentInfos", studentInfos);
        log.info("--- 【tranceID为: {}】查询数据库后的studentInfos：{}  ---", AuthorContextHolder.getRequestTranceId(),studentInfos);
        return map;
    }

    @PostMapping(value = "/selectJdbcTemplate",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public Object selectJdbcTemplateMethod(@RequestBody StudentInfo studentInfo) {
        log.info("--- 【tranceID为: {}】info接收来自前端传来的 studentInfo信息: {} ---",AuthorContextHolder.getRequestTranceId(), studentInfo);
        Map<String, Object> map = new HashMap<>();
        String sql = "select id,name,age,gender from student where gender = ?";
        List<Map<String, Object>> studentInfos = jdbcTemplate.queryForList(sql, studentInfo.getGender());
        map.put("studentInfos", studentInfos);
        log.info("--- 【tranceID为: {}】查询数据库后的studentInfos：{}  ---",AuthorContextHolder.getRequestTranceId(), studentInfos);
        return map;
    }

//    @GetMapping(value = "/testAsync")
//    public void asyncMethod(String to, String subject, String content) {
//        log.info("--- info接收来自前端传来的信息 to : {},subject : {},content : {} ---",to,subject,content);
//        studentInfoService.testEmailByAsync(to,subject,content);
//    }

    @GetMapping("/viewCurrentUserInfo")
    public Object viewCurrentUserInfoMethod(){
        log.info("--- 【tranceID为: {}】---",AuthorContextHolder.getRequestTranceId());
        log.info("--- 【currentAuthor为: {}】---",AuthorContextHolder.getCurrentAuthor());
        log.info("--- 【authorUserName为: {}】---",AuthorContextHolder.getAuthorUserName());
        log.info("--- 【authorId为: {}】---",AuthorContextHolder.getAuthorId());
        Map<String,Object> map = new HashMap<>();
        map.put("tranceID",AuthorContextHolder.getRequestTranceId());
        map.put("currentAuthor",AuthorContextHolder.getCurrentAuthor());
        map.put("authorUserName",AuthorContextHolder.getAuthorUserName());
        map.put("authorId",AuthorContextHolder.getAuthorId());
        return map;
    }

}
