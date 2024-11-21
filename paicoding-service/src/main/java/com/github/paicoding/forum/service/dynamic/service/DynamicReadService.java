package com.github.paicoding.forum.service.dynamic.service;

import com.github.paicoding.forum.api.model.vo.PageListVo;
import com.github.paicoding.forum.api.model.vo.PageParam;
import com.github.paicoding.forum.api.model.vo.dynamic.dto.DynamicDTO;
import com.github.paicoding.forum.service.dynamic.repository.entity.DynamicDO;

import java.util.List;

public interface DynamicReadService {
    /**
     * 查询基础的动态信息
     *
     * @param dynamicId
     * @return
     */
    DynamicDO queryBasicDynamic(Long dynamicId);
//    /**
//     * 查询动态详情，包括正文内容，分类、标签等信息
//     *
//     * @param dynamicId
//     * @return
//     */
//    DynamicDTO queryDetailDynamicInfo(Long dynamicId);
//    /**
//     * 查询动态所有的关联信息，正文，分类，标签，阅读计数+1，当前登录用户是否点赞、评论过
//     *
//     * @param dynamicId   动态id
//     * @param currentUser 当前查看的用户ID
//     * @return
//     */
//    DynamicDTO queryFullDynamicInfo(Long dynamicId, Long currentUser);
    /**
     * 查询某个标签下的动态，支持翻页
     *
     * @param tagId
     * @param page
     * @return
     */
    PageListVo<DynamicDTO> queryDynamicsByTag(Long tagId, PageParam page);
    /**
     * 文章实体补齐统计、作者、分类标签等信息
     *
     * @param records
     * @param pageSize
     * @return
     */
    PageListVo<DynamicDTO> buildDynamicListVo(List<DynamicDO> records, long pageSize);

    /**
     * 查询某个分类下的动态，支持翻页
     *
     * @param categoryId
     * @param page
     * @return
     */
    PageListVo<DynamicDTO> queryDynamicsByCategory(Long categoryId, PageParam page);
}
