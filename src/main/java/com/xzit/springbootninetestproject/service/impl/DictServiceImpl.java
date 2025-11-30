package com.xzit.springbootninetestproject.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xzit.springbootninetestproject.entity.Dict;
import com.xzit.springbootninetestproject.mapper.DictMapper;
import com.xzit.springbootninetestproject.service.DictService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.*;
import java.util.concurrent.TimeUnit;

/**
 * @project=SpringBootNineTestProject
 * @package=com.xzit.springbootninetestproject.service.impl
 * @author= cenMengYuan
 * @date=2025/9/12
 * @Version=1.0
 */
@Service
@Slf4j
public class DictServiceImpl
        extends ServiceImpl<DictMapper, Dict>
        implements DictService {

    @Autowired
    private DictMapper dictMapper;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    private static final String REDIS_DICT_KEY = "erp:dict:";

    /**
     * 初始化或刷新所有数据字典到Redis
     * 结构：Hash。Key: erp:dict:{dict_type}, Field: {dict_code}, Value: {dict_value}
     */
    @Override
    @PostConstruct //该注解：项目启动后执行一次
    public void initDictCache() {
        log.info("开始初始化数据字典缓存...");
        //1. 查询字典表中所有数据
        List<Dict> dictList = dictMapper.selectAll();

        //2. 先按字典类型粗略的分组
        Map<String, List<Dict>> startMap = new HashMap<>();
        Set<String> dictSet = new TreeSet<>();
        for (Dict dict : dictList) {
            dictSet.add(dict.getDictType());
        }
        for (String next : dictSet) {
            List<Dict> dictTempList = new LinkedList<>();
            for (Dict dict : dictList) {
                if (next.equals(dict.getDictType())) {
                    dictTempList.add(dict);
                }
            }
            startMap.put(next, dictTempList);
        }

        //3. 最后按字典类型详细的分组到Redis缓存中
        for (String elementType : dictSet) {
            Map<String, String> dictItem = new HashMap<>();
            String dictKey = REDIS_DICT_KEY + elementType;
            List<Dict> list = startMap.get(elementType);
            for (Dict dict : list) {
                dictItem.put(dict.getDictCode(), dict.getDictValue());
            }
            //3.1 存入Redis Hash中
            redisTemplate.opsForHash().putAll(dictKey, dictItem);
            //3.2 设置过期时间，例如7天，避免冷数据永驻内存
            redisTemplate.expire(dictKey, 7, TimeUnit.DAYS);
        }
        log.info("数据字典缓存初始化完成。");
    }

    /**
     * 根据字典类型和字典编码获取字典值（核心方法）
     */
    @Override
    public String getDictValue(String dictType, String dictCode) {
        //1. 直接获取存储在Redis的Hash中，dictKey对应的所有字典项
        String dictKey = REDIS_DICT_KEY + dictType;

        //2. 根据dictKey以及hashKey获取相应的值
        Object dictVal = redisTemplate.opsForHash().get(dictKey, dictCode);
        if (dictVal != null) {
            return (String) dictVal;
        }

        //3. 如果在缓存中没有找到相应的值-为空,可能是新添的字典数据,因此直接到数据库中查询并将其缓存到Redis中
        Dict dict = dictMapper.selectByTypeAndCode(dictType, dictCode);
        if (dict != null) {
            //3.1 存入Redis Hash中
            redisTemplate.opsForHash().put(dictKey, dictCode, dict.getDictValue());
            //3.2 为这个dictKey键重新设置过期时间，例如7天，避免冷数据永驻内存
            redisTemplate.expire(dictKey, 7, TimeUnit.DAYS);
            return dict.getDictValue();
        }

        //4. 都没有找到就返回为空
        return null;
    }

    /**
     * 根据字典类型获取整个字典项
     */
    @Override
    public Map<String, String> getDictByType(String dictType) {
        //1. 直接获取存储在Redis的Hash中，dictKey对应的所有字典项
        String dictKey = REDIS_DICT_KEY + dictType;

        //2. 根据dictKey获取相应的哈希键值对
        Map<Object, Object> objectMap = redisTemplate.opsForHash().entries(dictKey);
        Map<String, String> stringMap = new HashMap<>();
        if (!objectMap.isEmpty()) {
            for (Map.Entry<Object, Object> entry : objectMap.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                // 尝试将键和值转换为 String
                String strKey = key != null ? key.toString() : null;
                String strValue = value != null ? value.toString() : null;
                stringMap.put(strKey, strValue);
            }
        }

        //3. 如果没有在Redis的hash中找到就到数据库中查找，并同步到Redis中
        if (objectMap.isEmpty()) {
            List<Dict> dicts = dictMapper.selectByType(dictType);
            if (dicts != null && !dicts.isEmpty()) {
                Map<String, String> resultMap = new HashMap<>();
                for (Dict dict : dicts) {
                    resultMap.put(dict.getDictCode(), dict.getDictValue());
                }
                //3.1 存入Redis Hash中
                redisTemplate.opsForHash().putAll(dictKey, resultMap);
                //3.2 设置过期时间，例如7天，避免冷数据永驻内存
                redisTemplate.expire(dictKey, 7, TimeUnit.DAYS);
                return resultMap;
            }
        }

        return stringMap;
    }

    /**
     * 当数据字典发生增删改时，同步更新缓存
     */
    @Override
    public void updateDict(Dict dict) {
        //1. 更新数据库
        dictMapper.updateById(dict);

        //2. 清除Redis中对应的整个Hash（简单粗暴但保证一致性）
        String redisKey = REDIS_DICT_KEY + dict.getDictType();
        redisTemplate.delete(redisKey);
    }
}
