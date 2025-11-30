package com.xzit.springbootninetestproject.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xzit.springbootninetestproject.entity.Dict;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.mapper
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@Mapper
public interface DictMapper extends BaseMapper<Dict> {

    /**
     * 该方法查询字典表的全部数据
     *
     * @return
     */
    List<Dict> selectAll();

    /**
     * 该方法根据字典类型和字典编码查询字典表获取唯一对象数据
     * @param dictType
     * @param dictCode
     * @return
     */
    Dict selectByTypeAndCode(@Param("dictType") String dictType,
                             @Param("dictCode") String dictCode);

    /**
     * 该方法通过参数字典类型查询字典表中那一组的所有字典项
     * @param dictType
     * @return
     */
    List<Dict> selectByType(String dictType);

    /**
     * 该方法通过对象字典中的主键ID，更新对应字典表下的ID的数据
     * @param dict
     * @return
     */
    int updateDictById(Dict dict);
}
