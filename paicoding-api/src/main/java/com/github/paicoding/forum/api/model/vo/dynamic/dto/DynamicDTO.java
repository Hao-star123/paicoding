package com.github.paicoding.forum.api.model.vo.dynamic.dto;

import com.github.paicoding.forum.api.model.enums.DynamicReadTypeEnum;
import com.github.paicoding.forum.api.model.vo.dynamic.dto.CategoryDTO;
import com.github.paicoding.forum.api.model.vo.dynamic.dto.TagDTO;

import com.github.paicoding.forum.api.model.vo.user.dto.DynamicFootCountDTO;
import com.github.paicoding.forum.api.model.vo.user.dto.SimpleUserInfoDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 动态信息
 * <p>
 * DTO 定义返回给web前端的实体类 (VO)
 *
 * @author Hao.dev
 * @date 2024/11/16
 */
@Data
public class DynamicDTO implements Serializable {
    private static final long serialVersionUID = -793906904770296838L;

    private Long dynamicId;

    /**
     * 作者uid
     */
    private Long author;

    /**
     * 作者名
     */
    private String authorName;

    /**
     * 作者头像
     */
    private String authorAvatar;


    /**
     * 动态文本内容
     */
    private String shortText;

    /**
     * 图片列表
     */
    private List<String> imagesUrl;

    /**
     * 阅读类型
     * @see DynamicReadTypeEnum#getType()
     */
    private Integer readType;

    /**
     * 0 未发布 1 已发布
     */
    private Integer status;

    /**
     * ture 表示可以阅读 false 表示无法阅读全文
     */
    private Boolean canRead;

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
     * 创建时间
     */
    private Long createTime;

    /**
     * 最后更新时间
     */
    private Long lastUpdateTime;

    /**
     * 分类
     */
    private CategoryDTO category;

    /**
     * 标签
     */
    private List<TagDTO> tags;

    /**
     * 表示当前查看的用户是否已经点赞过
     */
    private Boolean praised;

    /**
     * 表示当用户是否评论过
     */
    private Boolean commented;

    /**
     * 表示当前用户是否收藏过
     */
    private Boolean collected;

    /**
     * 文章对应的统计计数
     */
    private DynamicFootCountDTO count;

    /**
     * 点赞用户信息
     */
    private List<SimpleUserInfoDTO> praisedUsers;
}


