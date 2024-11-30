package com.github.paicoding.forum.web.front.temp;

import lombok.Data;

@Data
public class IconData {
    private String imageUrl;
    private String name;
    private int id;
    private String targetUrl;

    public IconData(String imageUrl, String name, int id, String targetUrl) {
        this.imageUrl = imageUrl;
        this.name = name;
        this.id = id;
        this.targetUrl = targetUrl;
    }
}