package com.github.paicoding.forum.api.model.vo.user.dto;

import lombok.Data;

/**
 * 动态足迹计数
 *
 * @author Hao.dev
 * @date 2024/11/16
 */

@Data
public class DynamicFootCountDTO {
    /**
     * 动态点赞数
     */
    private Integer  praiseCount;

    /**
     * 动态被阅读数
     */
    private Integer  readCount;

    /**
     * 动态被收藏数
     */
    private Integer  collectionCount;

    /**
     * 评论数
     */
    private Integer commentCount;

    public DynamicFootCountDTO() {
        praiseCount = 0;
        readCount = 0;
        collectionCount = 0;
        commentCount = 0;
    }
}

