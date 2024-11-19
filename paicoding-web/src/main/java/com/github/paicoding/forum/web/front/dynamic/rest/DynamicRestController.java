package com.github.paicoding.forum.web.front.dynamic.rest;

import com.github.paicoding.forum.api.model.context.ReqInfoContext;
import com.github.paicoding.forum.api.model.vo.article.ArticlePostReq;
import com.github.paicoding.forum.api.model.vo.dynamic.DynamicPostReq;
import com.github.paicoding.forum.core.mdc.MdcDot;
import com.github.paicoding.forum.core.permission.Permission;
import com.github.paicoding.forum.core.permission.UserRole;
import com.github.paicoding.forum.service.dynamic.service.DynamicWriteService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 返回json格式数据
 *
 * @author YiHui
 * @date 2022/9/2
 */
@Slf4j
@RequestMapping(path = "dynamic/api")
@RestController
public class DynamicRestController {
    @Autowired
    private DynamicWriteService dynamicWriteService;
    @Permission(role = UserRole.LOGIN)
    @PostMapping(path = "post")
    @MdcDot(bizCode = "#req.dynamicId")
    public void post(@RequestBody DynamicPostReq req , HttpServletResponse response) throws IOException {
        log.info("post");
        log.info("DynamicPostReq:{}",req);
        Long id=dynamicWriteService.saveDynamic(req, ReqInfoContext.getReqInfo().getUserId());
        log.info("Dynamicid:{}",id);
    }

}
