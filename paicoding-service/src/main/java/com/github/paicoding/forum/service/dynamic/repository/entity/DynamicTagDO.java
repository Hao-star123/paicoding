package com.github.paicoding.forum.service.dynamic.repository.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.github.paicoding.forum.api.model.entity.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dynamic_tag")
public class DynamicTagDO extends BaseDO {
    private static final long serialVersionUID = 1L;

    /**
     * 动态ID
     */
    private Long dynamicId;

    /**
     * 标签id
     */
    private Long tagId;

    private Integer deleted;
}
