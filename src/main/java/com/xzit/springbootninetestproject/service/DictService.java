package com.xzit.springbootninetestproject.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xzit.springbootninetestproject.entity.Dict;

import java.util.Map;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.service
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
public interface DictService extends IService<Dict> {

    /**
     * 初始化或刷新所有数据字典到Redis
     * 结构：Hash。Key: erp:dict:{dict_type}, Field: {dict_code}, Value: {dict_value}
     */
    void initDictCache();

    /**
     * 根据字典类型和字典编码获取字典值（核心方法）
     */
    String getDictValue(String dictType, String dictCode);

    /**
     * 根据字典类型获取整个字典项
     */
    Map<String, String> getDictByType(String dictType);

    /**
     * 当字典数据发生增删改时，同步更新缓存
     */
    void updateDict(Dict dict);

}
