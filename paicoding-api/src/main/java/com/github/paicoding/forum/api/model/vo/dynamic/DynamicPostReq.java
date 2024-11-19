package com.github.paicoding.forum.api.model.vo.dynamic;


import com.github.paicoding.forum.api.model.enums.DynamicReadTypeEnum;
import com.github.paicoding.forum.api.model.enums.PushStatusEnum;
import lombok.Data;

import java.io.Serializable;
import java.util.List;
import java.util.Set;

/**
 * 发布动态请求参数
 *
 * @author YiHui
 * @date 2022/7/24
 */
@Data
public class DynamicPostReq implements Serializable {
    /**
     * 动态ID， 当存在时，表示更新文章
     */
    private Long dynamicId;

    /**
     * 分类
     */
    private Long categoryId;

    /**
     * 标签
     */
    private Set<Long> tagIds;

    /**
     * 动态文本内容
     */
    private String shortText;

    /**
     * 图片列表
     */
    private List<String> imagesUrl;

    /**
     * 状态：0-未发布，1-已发布
     *
     * @see com.github.paicoding.forum.api.model.enums.PushStatusEnum
     */
    private Integer status;


    /**
     * POST 发表, SAVE 暂存 DELETE 删除
     */
    private String actionType;


    /**
     * 文章阅读类型
     *
     * @see DynamicReadTypeEnum#getType()
     */
    private Integer readType;

    public PushStatusEnum pushStatus() {
        if ("post".equalsIgnoreCase(actionType)) {
            return PushStatusEnum.ONLINE;
        } else {
            return PushStatusEnum.OFFLINE;
        }
    }

    public boolean deleted() {
        return "delete".equalsIgnoreCase(actionType);
    }
}
