package com.github.paicoding.forum.web.front.temp;

import com.github.paicoding.forum.api.model.vo.ResVo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(path = "/liveky-api/guide/")
public class tempController {
    @GetMapping("/findGuideBanner")
    public ResVo<GuideBannerResponse> findGuideBanner(@RequestParam(required = false) Integer userId) {
        List<GuideBanner> items = new ArrayList<>();
        items.add(new GuideBanner("Live 科艺",
                "Intelligent customer service",
                "https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/welcomeGuidePage/artificial-intelligence-guide.svg",
                "在浙理 AI Chat",
                "基于GPT的智能客服，即时高效解答您的问题"));
        items.add(new GuideBanner("Live 科艺",
                "Notice Announcement", "https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/welcomeGuidePage/reminder-note-isometric-0afea.svg",
                "通知与公告",
                "校历 教务 团委 竞赛公告通知一览"));
        items.add(new GuideBanner("Live 科艺",
                "Navigation",
                "https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/welcomeGuidePage/navigation-two-color.svg",
                "地图与导航",
                "校园地图轻松览，公交位置随时查"));
        items.add(new GuideBanner("Live 科艺",
                "Personal campus information query",
                "https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/welcomeGuidePage/calendar-two-color.svg",
                "个人校园信息",
                "个人校园信息 课表 校园黄页轻松查"));
        items.add(new GuideBanner("Live 科艺",
                "Customized Campus Forum",
                "https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/welcomeGuidePage/mention-15.svg",
                "定制化校园论坛",
                "定制校园论坛，文章动态随心发。\n" +
                        "专栏聚焦热点，活动招募一触即达。"));
        items.add(new GuideBanner("Live 科艺",
                "Personalized Campus Market",
                "https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/welcomeGuidePage/order-confirmed-1-29.svg",
                "个性化校园集市",
                "个性化校园集市、失物招领，二手交易、求购物品一键完成。\n" +
                        "让每件物品都能找到归宿。轻松买卖，便捷生活。"));
        items.add(new GuideBanner("Live 科艺",
                "Campus feedback",
                "https://liveky-mini.oss-cn-hangzhou.aliyuncs.com/welcomeGuidePage/consulting-two-color.svg",
                "校园意见反馈渠道",
                "由管理人员专职对接，您的意见让校园更加美好"));
        return ResVo.ok(new GuideBannerResponse(items));
    }

    public static class GuideBannerResponse {
        private List<GuideBanner> items;

        public GuideBannerResponse(List<GuideBanner> items) {
            this.items = items;
        }

        public List<GuideBanner> getItems() {
            return items;
        }

        public void setItems(List<GuideBanner> items) {
            this.items = items;
        }
    }
}
