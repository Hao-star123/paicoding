package com.github.paicoding.forum.service.dynamic.repository.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.github.paicoding.forum.api.model.vo.dynamic.dto.TagDTO;
import com.github.paicoding.forum.service.dynamic.repository.entity.DynamicTagDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;
/**
 * 动态标签映mapper接口
 *
 * @author louzai
 * @date 2022-07-18
 */
public interface DynamicTagMapper extends BaseMapper<DynamicTagDO> {
    /**
     * 查询动态标签
     *
     * @param dynamicId
     * @return
     */
    List<TagDTO> listDynamicTagDetails(@Param("dynamicId") Long dynamicId);
}