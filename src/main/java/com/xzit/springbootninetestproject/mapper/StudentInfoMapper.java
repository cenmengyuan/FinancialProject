package com.xzit.springbootninetestproject.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xzit.springbootninetestproject.entity.StudentInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @project=SpringBootTest01
 * @package=com.webpro.springboottest01.mapper
 * @author= cenMengYuan
 * @date=2025/8/22
 * @Version=1.0
 */
@Mapper
public interface StudentInfoMapper extends BaseMapper<StudentInfo> {

    int myInsert(StudentInfo studentInfo);

    int myDeleteById(int stuId);

    int myUpdateByInfo(StudentInfo studentInfo);

    List<StudentInfo> mySelectByInfo(StudentInfo studentInfo);
}
