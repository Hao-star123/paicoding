package com.github.paicoding.forum.service.dynamic.repository.dao;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.paicoding.forum.api.model.enums.YesOrNoEnum;

import com.github.paicoding.forum.api.model.vo.dynamic.dto.TagDTO;
import com.github.paicoding.forum.service.dynamic.repository.entity.DynamicTagDO;
import com.github.paicoding.forum.service.dynamic.repository.mapper.DynamicTagMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
@Repository
public class DynamicTagDao extends ServiceImpl<DynamicTagMapper, DynamicTagDO> {
    /**
     * 批量保存
     *
     * @param dynamicId
     * @param tags
     */
    public void batchSave(Long dynamicId, Collection<Long> tags) {
        List<DynamicTagDO> insertList = new ArrayList<>(tags.size());
        tags.forEach(s -> {
            DynamicTagDO tag = new DynamicTagDO();
            tag.setTagId(s);
            tag.setDynamicId(dynamicId);
            tag.setDeleted(YesOrNoEnum.NO.getCode());
            insertList.add(tag);
        });
        saveBatch(insertList);
    }

    /**
     * 更新动态标签
     * 1. 原来有，新的没有；则删除旧的
     * 2. 原来有，新的改变，则替换旧的
     * 3. 原来没有，新的有，则插入
     *
     * @param dynamicId
     * @param newTags
     */
    public void updateTags(Long dynamicId, Set<Long> newTags) {
        List<DynamicTagDO> dbTags = listDynamicTags(dynamicId);
        // 在旧的里面，不在新的里面的标签，设置为删除
        List<Long> toDeleted = new ArrayList<>();
        dbTags.forEach(tag -> {
            if (!newTags.contains(tag.getTagId())) {
                toDeleted.add(tag.getId());
            } else {
                // 移除已经存在的记录
                newTags.remove(tag.getTagId());
            }
        });
        if (!toDeleted.isEmpty()) {
            baseMapper.deleteBatchIds(toDeleted);
        }

        if (!newTags.isEmpty()) {
            batchSave(dynamicId, newTags);
        }
    }
    /**
     * 查询动态标签
     *
     * @param dynamicId
     * @return
     */
    public List<TagDTO> queryDynamicTagDetails(Long dynamicId) {
        return baseMapper.listDynamicTagDetails(dynamicId);
    }

    public List<DynamicTagDO> listDynamicTags(@Param("dynamicId") Long dynamicId) {
        return lambdaQuery().eq(DynamicTagDO::getDynamicId, dynamicId).eq(DynamicTagDO::getDeleted, YesOrNoEnum.NO.getCode()).list();
    }
}
