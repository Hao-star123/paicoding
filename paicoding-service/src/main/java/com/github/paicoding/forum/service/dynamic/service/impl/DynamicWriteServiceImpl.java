package com.github.paicoding.forum.service.dynamic.service.impl;


import com.github.paicoding.forum.api.model.context.ReqInfoContext;

import com.github.paicoding.forum.api.model.enums.*;
import com.github.paicoding.forum.api.model.enums.user.DynamicEventEnum;
import com.github.paicoding.forum.api.model.event.DynamicMsgEvent;
import com.github.paicoding.forum.api.model.exception.ExceptionUtil;
import com.github.paicoding.forum.api.model.vo.constants.StatusEnum;
import com.github.paicoding.forum.api.model.vo.dynamic.DynamicPostReq;
import com.github.paicoding.forum.api.model.vo.user.dto.BaseUserInfoDTO;
import com.github.paicoding.forum.core.permission.UserRole;
import com.github.paicoding.forum.core.util.NumUtil;
import com.github.paicoding.forum.core.util.SpringUtil;
import com.github.paicoding.forum.core.util.id.IdUtil;
import com.github.paicoding.forum.service.dynamic.converter.DynamicConverter;
import com.github.paicoding.forum.service.dynamic.repository.dao.DynamicDao;
//import com.github.paicoding.forum.service.dynamic.repository.dao.DynamicTagDao;
import com.github.paicoding.forum.service.dynamic.repository.dao.DynamicTagDao;
import com.github.paicoding.forum.service.dynamic.repository.entity.DynamicDO;
import com.github.paicoding.forum.service.dynamic.service.DynamicWriteService;
import com.github.paicoding.forum.service.image.service.ImageService;
import com.github.paicoding.forum.service.user.service.AuthorWhiteListService;
import com.github.paicoding.forum.service.user.service.UserFootService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.transaction.support.TransactionCallback;

import javax.annotation.Resource;
import java.util.Date;
import java.util.Objects;
import java.util.Set;

@Slf4j
@Service
public class DynamicWriteServiceImpl implements DynamicWriteService {
    private final DynamicDao dynamicDao;
    private final DynamicTagDao dynamicTagDao;
    @Autowired
    private UserFootService userFootService;
    @Autowired
    private ImageService imageService;
    @Resource
    private TransactionTemplate transactionTemplate;

    @Autowired
    private AuthorWhiteListService articleWhiteListService;

    public DynamicWriteServiceImpl(DynamicDao dynamicDao, DynamicTagDao dynamicTagDao) {
        this.dynamicDao = dynamicDao;
        this.dynamicTagDao = dynamicTagDao;
    }
    /**
     * 保存文章，当dynamicId存在时，表示更新记录； 不存在时，表示插入
     *
     * @param req
     * @return
     */
    @Override
    public Long saveDynamic(DynamicPostReq req, Long author) {
        DynamicDO dynamic = DynamicConverter.toDynamicDo(req, author);
        log.info("动态转换成功");
        return transactionTemplate.execute(new TransactionCallback<Long>() {
            @Override
            public Long doInTransaction(TransactionStatus status) {
                Long dynamicId;
                if (NumUtil.nullOrZero(req.getDynamicId())) {
                    dynamicId = insertDynamic(dynamic, req.getTagIds());
                    log.info("动态发布成功! title={}", req.getShortText());
                } else {
                    dynamicId = updateDynamic(dynamic, req.getTagIds());
                    log.info("动态更新成功！ title={}", dynamic.getShortText());
                }
                return dynamicId;
            }
        });
    }

    /**
     * 新建文章
     *
     * @param dynamic
     * @param tags
     * @return
     */
    private Long insertDynamic(DynamicDO dynamic, Set<Long> tags) {
        if (needToReview(dynamic)) {
            // 非白名单中的作者发布动态需要进行审核
            dynamic.setStatus(PushStatusEnum.REVIEW.getCode());
        }
        log.info("初入动态");
        // 1. 保存文章
        // 使用分布式id生成文章主键
        Long dynamicId = IdUtil.genId();
        dynamic.setId(dynamicId);
        log.info("动态id:{}",dynamicId);

        dynamicDao.saveOrUpdate(dynamic);

        log.info("动态保存成功");


        // 3. 保存文章标签
        dynamicTagDao.batchSave(dynamicId, tags);
        log.info("动态标签保存成功");
        // 发布文章，阅读计数+1
        userFootService.saveOrUpdateUserFoot(DocumentTypeEnum.DYNAMIC, dynamicId, dynamic.getUserId(), dynamic.getUserId(), OperateTypeEnum.READ);
        log.info("动态发布成功");
        // todo 事件发布这里可以进行优化，一次发送多个事件？ 或者借助bit知识点来表示多种事件状态
        // 发布文章创建事件
        SpringUtil.publishEvent(new DynamicMsgEvent<>(this, DynamicEventEnum.CREATE, dynamic));
        // 文章直接上线时，发布上线事件
        SpringUtil.publishEvent(new DynamicMsgEvent<>(this, DynamicEventEnum.ONLINE, dynamic));
        return dynamicId;
    }

    /**
     * 更新文章
     *
     * @param dynamic
     * @param tags
     * @return
     */
    private Long updateDynamic(DynamicDO dynamic, Set<Long> tags) {
        // fixme 待补充动态的历史版本支持：若文章处于审核状态，则直接更新上一条记录；否则新插入一条记录
        if (needToReview(dynamic)) {
            // 非白名单中的作者发布动态需要进行审核
            dynamic.setStatus(PushStatusEnum.REVIEW.getCode());
        }
        // 更新动态
        dynamic.setUpdateTime(new Date());
        dynamicDao.updateById(dynamic);

        // 标签更新
        if (tags != null && tags.size() > 0) {
            dynamicTagDao.updateTags(dynamic.getId(), tags);
        }

        // 发布动态待审核事件
        if (dynamic.getStatus() == PushStatusEnum.ONLINE.getCode()) {
            // 修改之后依然直接上线 （对于白名单作者而言）
            SpringUtil.publishEvent(new DynamicMsgEvent<>(this, DynamicEventEnum.ONLINE, dynamic));
        } else if (dynamic.getStatus() == PushStatusEnum.REVIEW.getCode()) {
            // 非白名单作者，修改再审核中的动态，依然是待审核状态
            SpringUtil.publishEvent(new DynamicMsgEvent<>(this, DynamicEventEnum.REVIEW, dynamic));
        }
        return dynamic.getId();
    }

    /**
     * 删除文章
     *
     * @param dynamicId
     */
    @Override
    public void deleteDynamic(Long dynamicId, Long loginUserId) {
        DynamicDO dto = dynamicDao.getById(dynamicId);
        log.info("动态删除");
        log.info("动态:{}",dto);
        if (dto != null && !Objects.equals(dto.getUserId(), loginUserId)) {
            // 没有权限
            throw ExceptionUtil.of(StatusEnum.FORBID_ERROR_MIXED, "请确认文章是否属于您!");
        }
        log.info("拥有权限功");
        if (dto != null && dto.getDeleted() != YesOrNoEnum.YES.getCode()) {
            dto.setDeleted(YesOrNoEnum.YES.getCode());
            dynamicDao.updateById(dto);

            // 发布文章删除事件
            SpringUtil.publishEvent(new DynamicMsgEvent<>(this, DynamicEventEnum.DELETE, dto));
        }
    }
    /**
     * 非白名单的用户，发布的文章需要先进行审核
     *
     * @param dynamic
     * @return
     */
    private boolean needToReview(DynamicDO dynamic) {
        // 把 admin 用户加入白名单
        BaseUserInfoDTO user = ReqInfoContext.getReqInfo().getUser();
        if (user.getRole() != null && user.getRole().equalsIgnoreCase(UserRole.ADMIN.name())) {
            return false;
        }
        //fixme 临时使用文章的白名单用户判断方案
        return dynamic.getStatus() == PushStatusEnum.ONLINE.getCode() && !articleWhiteListService.authorInArticleWhiteList(dynamic.getUserId());
    }
}
