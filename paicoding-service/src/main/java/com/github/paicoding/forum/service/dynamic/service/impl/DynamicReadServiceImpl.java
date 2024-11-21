package com.github.paicoding.forum.service.dynamic.service.impl;

import com.github.paicoding.forum.api.model.vo.PageListVo;
import com.github.paicoding.forum.api.model.vo.PageParam;
import com.github.paicoding.forum.api.model.vo.dynamic.dto.DynamicDTO;
import com.github.paicoding.forum.api.model.vo.user.dto.BaseUserInfoDTO;
import com.github.paicoding.forum.service.article.service.CategoryService;
import com.github.paicoding.forum.service.dynamic.converter.DynamicConverter;
import com.github.paicoding.forum.service.dynamic.repository.dao.DynamicDao;
import com.github.paicoding.forum.service.dynamic.repository.dao.DynamicTagDao;
import com.github.paicoding.forum.service.dynamic.repository.entity.DynamicDO;
import com.github.paicoding.forum.service.dynamic.service.DynamicReadService;
import com.github.paicoding.forum.service.statistics.service.CountService;
import com.github.paicoding.forum.service.user.service.UserFootService;
import com.github.paicoding.forum.service.user.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class DynamicReadServiceImpl implements DynamicReadService {
    @Autowired
    private DynamicDao dynamicDao;
    @Autowired
    private DynamicTagDao dynamicTagDao;
    @Autowired
    private CategoryService categoryService;
    @Autowired
    private CountService countService;
    @Autowired
    private UserService userService;
    /**
     * 在一个项目中，UserFootService 就是内部服务调用
     * 拆微服务时，这个会作为远程服务访问
     */
    @Autowired
    private UserFootService userFootService;

    @Override
    public DynamicDO queryBasicDynamic(Long dynamicId) {
        return dynamicDao.getById(dynamicId);
    }
    @Override
    public PageListVo<DynamicDTO> queryDynamicsByTag(Long tagId, PageParam page) {
        List<DynamicDO> records = dynamicDao.listRelatedDynamicsOrderByReadCount(null, Arrays.asList(tagId), page);
        return buildDynamicListVo(records, page.getPageSize());
    }
    /**
     * 补全动态的阅读计数、作者、分类、标签等信息
     *
     * @param record
     * @return
     */

    private DynamicDTO fillDynamicRelatedInfo(DynamicDO record) {
        DynamicDTO dto = DynamicConverter.toDto(record);
        // 分类信息
        dto.getCategory().setCategory(categoryService.queryCategoryName(record.getCategoryId()));
        // 标签列表
        dto.setTags(dynamicTagDao.queryDynamicTagDetails(record.getId()));
        // 阅读计数统计
        dto.setCount(countService.queryDynamicStatisticInfo(record.getId()));
        // 作者信息
        BaseUserInfoDTO author = userService.queryBasicUserInfo(dto.getAuthor());
        dto.setAuthorName(author.getUserName());
        dto.setAuthorAvatar(author.getPhoto());
        return dto;
    }
    @Override
    public PageListVo<DynamicDTO> buildDynamicListVo(List<DynamicDO> records, long pageSize) {
        List<DynamicDTO> result = records.stream().map(this::fillDynamicRelatedInfo).collect(Collectors.toList());
        return PageListVo.newVo(result, pageSize);
    }
    /**
     * 查询动态列表
     *
     * @param categoryId
     * @param page
     * @return
     */
    @Override
    public PageListVo<DynamicDTO> queryDynamicsByCategory(Long categoryId, PageParam page) {
        List<DynamicDO> records = dynamicDao.listDynamicsByCategoryId(categoryId, page);
        return buildDynamicListVo(records, page.getPageSize());
    }
}
