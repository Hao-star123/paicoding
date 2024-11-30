package com.github.paicoding.forum.web.front.temp;

import lombok.Data;

@Data
public class GuideBanner {
    private String organization;
    private String organizationNext;
    private String imageSrc;
    private String title;
    private String company;

    // 添加一个接受五个参数的构造函数
    public GuideBanner(String organization, String organizationNext, String imageSrc, String title, String company) {
        this.organization = organization;
        this.organizationNext = organizationNext;
        this.imageSrc = imageSrc;
        this.title = title;
        this.company = company;
    }
}