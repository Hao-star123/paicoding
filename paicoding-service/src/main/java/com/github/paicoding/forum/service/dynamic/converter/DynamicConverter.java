package com.github.paicoding.forum.service.dynamic.converter;

import com.github.paicoding.forum.api.model.enums.DynamicReadTypeEnum;
import com.github.paicoding.forum.api.model.enums.YesOrNoEnum;
import com.github.paicoding.forum.api.model.vo.article.dto.CategoryDTO;
import com.github.paicoding.forum.api.model.vo.dynamic.DynamicPostReq;
import com.github.paicoding.forum.api.model.vo.dynamic.dto.DynamicDTO;
import com.github.paicoding.forum.service.dynamic.repository.entity.DynamicDO;
import com.github.paicoding.forum.service.dynamic.repository.entity.DynamicDO;
import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;

/**
 * 动态转换
 * <p>
 *
 * @author Hao.dev
 * @date 2024-11-16
 */
@Slf4j
public class DynamicConverter {
    public static DynamicDO toDynamicDo(DynamicPostReq req, Long author) {
        DynamicDO dynamic = new DynamicDO();
        // 设置作者ID
        dynamic.setUserId(author);
        dynamic.setId(req.getDynamicId());
        dynamic.setCategoryId(req.getCategoryId());
        dynamic.setShortText(req.getShortText());
        dynamic.setImagesUrl(req.getImagesUrl() == null ? "" : req.getImagesUrl().toString());
        dynamic.setStatus(req.pushStatus().getCode());
        dynamic.setDeleted(req.deleted() ? YesOrNoEnum.YES.getCode() : YesOrNoEnum.NO.getCode());
        dynamic.setReadType(req.getReadType() == null ? DynamicReadTypeEnum.NORMAL.getType() : req.getReadType());
        log.info(dynamic.toString());
        return dynamic;
    }
    public static DynamicDTO toDto(DynamicDO dynamicDO){
        if (dynamicDO == null) {
            return null;
        }
        DynamicDTO dynamicDTO = new DynamicDTO();
        dynamicDTO.setAuthor(dynamicDO.getUserId());
        dynamicDTO.setDynamicId(dynamicDO.getId());
        dynamicDTO.setShortText(dynamicDO.getShortText());
        dynamicDTO.setImagesUrl(Arrays.asList(dynamicDO.getImagesUrl().split(",")));
        dynamicDTO.setStatus(dynamicDO.getStatus());
        dynamicDTO.setCreateTime(dynamicDO.getCreateTime().getTime());
        dynamicDTO.setLastUpdateTime(dynamicDO.getUpdateTime().getTime());
        dynamicDTO.setOfficalStat(dynamicDO.getOfficalStat());
        dynamicDTO.setToppingStat(dynamicDO.getToppingStat());
        dynamicDTO.setCreamStat(dynamicDO.getCreamStat());
        dynamicDTO.setReadType(dynamicDO.getReadType());

        // 设置类目id
        dynamicDTO.setCategory(new CategoryDTO(dynamicDO.getCategoryId(), null));
        return dynamicDTO;
    }
}
