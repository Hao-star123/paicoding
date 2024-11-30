package com.github.paicoding.forum.web.front.temp;

import com.github.paicoding.forum.api.model.vo.ResVo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(path = "/liveky-api/index/")
public class TempIndexController {
    @GetMapping("/findBanner")
    public ResVo<BannerResponse> findBanner() {
        List<Banner> banners = new ArrayList<>();
        banners.add(new Banner(1, "2023-02-09 14:29:49", "2023-11-29 08:36:49", 0, "风景", "https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/indexBanner/fengjing.png", "", 1));
        banners.add(new Banner(2, "2023-02-09 14:29:59", "2023-11-29 08:37:53", 0, "光荣榜", "https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/indexBanner/guangrongbang.jpg", "", 2));
        banners.add(new Banner(3, "2023-02-09 14:30:04", "2023-11-29 08:37:42", 0, "教育精神", "https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/indexBanner/jiaoyujiajingshen.jpg", "", 3));
        return ResVo.ok(new BannerResponse(banners));
    }

    @GetMapping("/findCategory1")
    public ResVo<Category1Response> findIconData() {
        List<IconData> iconDataList = new ArrayList<>();
        iconDataList.add(new IconData("https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/icon/aichat.svg", "aichat", 1, "/pages/index/index"));
        iconDataList.add(new IconData("https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/icon/CheckIn.svg", "我的课表", 2, "/pages/index/index"));
        iconDataList.add(new IconData("https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/icon/Map.svg", "地图", 3, "/pages/school-map/school-map"));
        iconDataList.add(new IconData("https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/icon/CampusYellowPages.svg", "校园黄页", 4, "/pages/index/index"));
        iconDataList.add(new IconData("https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/icon/Feedback.svg", "意见反馈", 5, "/pages/index/index"));
        iconDataList.add(new IconData("https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/icon/CampusMarket.svg", "校园集市", 6, "/pages/index/index"));
        iconDataList.add(new IconData("https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/icon/BookBorrowing.svg", "图书借阅", 7, "/pages/index/index"));
        iconDataList.add(new IconData("https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/icon/CampusCard.svg", "校园卡", 8, "/pages/index/index"));
        iconDataList.add(new IconData("https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/icon/SchoolPhotos.svg", "学校美图", 9, "/pages/index/index"));
        iconDataList.add(new IconData("https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/icon/All.svg", "全部", 10, "/pages/index/index"));

        return ResVo.ok(new Category1Response(iconDataList));
    }

    public static class BannerResponse {
        private List<Banner> data;

        public BannerResponse(List<Banner> data) {
            this.data = data;
        }

        public List<Banner> getData() {
            return data;
        }

        public void setData(List<Banner> data) {
            this.data = data;
        }
    }

    public static class Category1Response {
        private List<IconData> data;

        public Category1Response(List<IconData> data) {
            this.data = data;
        }

        public List<IconData> getData() {
            return data;
        }

        public void setData(List<IconData> data) {
            this.data = data;
        }
    }
}