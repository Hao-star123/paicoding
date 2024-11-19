package com.github.paicoding.forum.service.dynamic.repository.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.github.paicoding.forum.api.model.vo.PageParam;
import com.github.paicoding.forum.service.dynamic.repository.entity.ReadCountDO;
import com.github.paicoding.forum.service.dynamic.repository.entity.DynamicDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface DynamicMapper extends BaseMapper<DynamicDO> {
    /**
     * 根据类目 + 标签查询动态
     *
     * @param category
     * @param tagIds
     * @param pageParam
     * @return
     */
    List<ReadCountDO> listDynamicByCategoryAndTags(@Param("categoryId") Long category,
                                                   @Param("tags") List<Long> tagIds,
                                                   @Param("pageParam") PageParam pageParam);
}
