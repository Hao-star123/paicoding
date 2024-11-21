
package com.github.paicoding.forum.web.front.dynamic.rest;

import com.github.paicoding.forum.api.model.vo.NextPageHtmlVo;
import com.github.paicoding.forum.api.model.vo.PageListVo;
import com.github.paicoding.forum.api.model.vo.PageParam;
import com.github.paicoding.forum.api.model.vo.ResVo;

import com.github.paicoding.forum.api.model.vo.dynamic.dto.DynamicDTO;
import com.github.paicoding.forum.service.dynamic.service.DynamicReadService;
import com.github.paicoding.forum.web.component.TemplateEngineHelper;
import com.github.paicoding.forum.web.global.BaseViewController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 文章列表
 *
 * @author yihui
 */
@RequestMapping(path = "dynamic/api/list")
@RestController
public class DynamicListRestController extends BaseViewController {
    @Autowired
    private DynamicReadService dynamicService;
    @Autowired
    private TemplateEngineHelper templateEngineHelper;

    /**
     * 分类下的动态列表
     *
     * @param categoryId 类目id
     * @param page 请求页
     * @param size 分页数
     * @return 动态列表
     */
    @GetMapping(path = "data/category/{category}")
    public ResVo<PageListVo<DynamicDTO>> categoryDataList(@PathVariable("category") Long categoryId,
                                                          @RequestParam(name = "page") Long page,
                                                          @RequestParam(name = "size", required = false) Long size) {
        PageParam pageParam = buildPageParam(page, size);
        PageListVo<DynamicDTO> list = dynamicService.queryDynamicsByCategory(categoryId, pageParam);
        return ResVo.ok(list);
    }




    /**
     * 标签下的动态列表
     *
     * @param tagId
     * @param page
     * @param size
     * @return
     */
    @GetMapping(path = "tag/{tag}")
    public ResVo<PageListVo<DynamicDTO>> tagList(@PathVariable("tag") Long tagId,
                                         @RequestParam(name = "page") Long page,
                                         @RequestParam(name = "size", required = false) Long size) {
        PageParam pageParam = buildPageParam(page, size);
        PageListVo<DynamicDTO> list = dynamicService.queryDynamicsByTag(tagId, pageParam);
        return ResVo.ok(list);
    }
}
