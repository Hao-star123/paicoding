package com.github.paicoding.forum.service.dynamic.repository.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.github.paicoding.forum.api.model.entity.BaseDO;
import com.github.paicoding.forum.api.model.enums.DynamicReadTypeEnum;
import com.github.paicoding.forum.api.model.enums.PushStatusEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 动态表
 *
 * @author Hao.dev
 * @date 2024-11-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dynamic")
public class DynamicDO extends BaseDO {
    private static final long serialVersionUID = 1L;

    /**
     * 作者
     */
    private Long userId;

    /**
     * 类目ID
     */
    private Long categoryId;

    /**
     * 动态文本内容
     */
    private String shortText;

    /**
     * 图片列表
     */
    private String imagesUrl;

    /**
     * 是否官方
     */
    private Integer officalStat;

    /**
     * 是否置顶
     */
    private Integer toppingStat;

    /**
     * 是否加精
     */
    private Integer creamStat;

    /**
     * 状态：0-未发布，1-已发布
     *
     * @see PushStatusEnum
     */
    private Integer status;


    /**
     * 是否删除
     */
    private Integer deleted;

    /**
     * 阅读类型
     *
     * @see DynamicReadTypeEnum#getType()
     */
    private Integer readType;
}
