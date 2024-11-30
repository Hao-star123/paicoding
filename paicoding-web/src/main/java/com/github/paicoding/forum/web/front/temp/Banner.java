package com.github.paicoding.forum.web.front.temp;

import lombok.Data;

@Data
public class Banner {
    private int id;
    private String createTime;
    private String updateTime;
    private int isDeleted;
    private String title;
    private String imageUrl;
    private String linkUrl;
    private int sort;
    public Banner(int id, String createTime, String updateTime, int isDeleted, String title, String imageUrl, String linkUrl, int sort) {
        this.id = id;
        this.createTime = createTime;
        this.updateTime = updateTime;
        this.isDeleted = isDeleted;
        this.title = title;
        this.imageUrl = imageUrl;
        this.linkUrl = linkUrl;
        this.sort = sort;
    }
}
