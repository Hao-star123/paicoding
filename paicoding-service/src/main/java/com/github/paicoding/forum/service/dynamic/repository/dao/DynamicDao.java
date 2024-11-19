package com.github.paicoding.forum.service.dynamic.repository.dao;



import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.github.paicoding.forum.api.model.context.ReqInfoContext;

import com.github.paicoding.forum.api.model.vo.dynamic.dto.DynamicDTO;
import com.github.paicoding.forum.api.model.vo.user.dto.BaseUserInfoDTO;
import com.github.paicoding.forum.core.permission.UserRole;
import com.github.paicoding.forum.service.article.repository.entity.ReadCountDO;
import com.github.paicoding.forum.service.dynamic.converter.DynamicConverter;
import com.github.paicoding.forum.service.dynamic.repository.mapper.DynamicMapper;

import com.github.paicoding.forum.service.dynamic.repository.entity.DynamicDO;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.github.paicoding.forum.api.model.enums.OfficalStatEnum;
import com.github.paicoding.forum.api.model.enums.PushStatusEnum;
import com.github.paicoding.forum.api.model.enums.YesOrNoEnum;
import com.github.paicoding.forum.api.model.vo.PageParam;
import com.github.paicoding.forum.service.dynamic.repository.mapper.DynamicMapper;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 文章相关DB操作
 * <p>
 * 多表结构的操作封装，只与DB操作相关
 *
 * @author louzai
 * @date 2022-07-18
 */
@Repository
public class DynamicDao extends ServiceImpl<DynamicMapper,DynamicDO> {
//    @Resource
//    private ReadCountMapper readCountMapper;
//    @Resource
//    private DynamicMapper dynamicMapper;
//
//    /**
//     * 查询文章详情
//     *
//     * @param dynamicId
//     * @return
//     */
//    public DynamicDTO queryDynamicDetail(Long dynamicId) {
//        // 查询文章记录
//        DynamicDO dynamic = baseMapper.selectById(dynamicId);
//        if (dynamic == null || Objects.equals(dynamic.getDeleted(), YesOrNoEnum.YES.getCode())) {
//            return null;
//        }
//
//        // 查询文章正文
//        DynamicDTO dto = DynamicConverter.toDto(dynamic);
//        if (showReviewContent(dynamic)) {
//            //fixme 这类内容的审核有问题
////            DynamicDetailDO detail = findLatestDetail(dynamicId);
////            dto.setShortText(detail.getContent());
//        } else {
//            // 对于审核中的文章，只有作者本人才能看到原文
//            dto.setShortText("### 文章审核中，请稍后再看");
//        }
//        return dto;
//    }
//    /**
//     * 判断展示审核中的字样，还是展示原文
//     *
//     * @param dynamic 文章实体
//     * @return false 表示需要展示审核中的字样 | true 表示展示原文
//     */
//    private boolean showReviewContent(DynamicDO dynamic) {
//        if (dynamic.getStatus() != PushStatusEnum.REVIEW.getCode()) {
//            return true;
//        }
//
//        BaseUserInfoDTO user = ReqInfoContext.getReqInfo().getUser();
//        if (user == null) {
//            return false;
//        }
//
//        // 作者本人和admin超管可以看到审核内容
//        return user.getUserId().equals(dynamic.getUserId()) || (user.getRole() != null && user.getRole().equalsIgnoreCase(UserRole.ADMIN.name()));
//    }
//    /**
//     * 根据相同的类目 + 标签进行推荐
//     *
//     * @param categoryId
//     * @param tagIds
//     * @return
//     */
//    public List<DynamicDO> listRelatedDynamicsOrderByReadCount(Long categoryId, List<Long> tagIds, PageParam pageParam) {
//        List<ReadCountDO> list = baseMapper.listDynamicByCategoryAndTags(categoryId, tagIds, pageParam);
//        if (CollectionUtils.isEmpty(list)) {
//            return new ArrayList<>();
//        }
//
//        List<Long> ids = list.stream().map(ReadCountDO::getDocumentId).collect(Collectors.toList());
//        List<DynamicDO> result = baseMapper.selectBatchIds(ids);
//        result.sort((o1, o2) -> {
//            int i1 = ids.indexOf(o1.getId());
//            int i2 = ids.indexOf(o2.getId());
//            return Integer.compare(i1, i2);
//        });
//        return result;
//    }
//    public List<DynamicDO> listDynamicsByCategoryId(Long categoryId, PageParam pageParam) {
//        if (categoryId != null && categoryId <= 0) {
//            // 分类不存在时，表示查所有
//            categoryId = null;
//        }
//        LambdaQueryWrapper<DynamicDO> query = Wrappers.lambdaQuery();
//        query.eq(DynamicDO::getDeleted, YesOrNoEnum.NO.getCode())
//                .eq(DynamicDO::getStatus, PushStatusEnum.ONLINE.getCode());
//
//        // 如果分页中置顶的四条数据，需要加上官方的查询条件
//        // 说明是查询官方的文章，非置顶的文章，只限制全部分类
//        if (categoryId == null && pageParam.getPageSize() == PageParam.TOP_PAGE_SIZE) {
//            query.eq(DynamicDO::getOfficalStat, OfficalStatEnum.OFFICAL.getCode());
//        }
//
//        Optional.ofNullable(categoryId).ifPresent(cid -> query.eq(DynamicDO::getCategoryId, cid));
//        query.last(PageParam.getLimitSql(pageParam))
//                .orderByDesc(DynamicDO::getToppingStat, DynamicDO::getCreateTime);
//        return baseMapper.selectList(query);
//    }
}
