package com.github.paicoding.forum.web.front.dynamic.rest;

import com.github.paicoding.forum.api.model.context.ReqInfoContext;
import com.github.paicoding.forum.api.model.enums.DocumentTypeEnum;
import com.github.paicoding.forum.api.model.enums.NotifyTypeEnum;
import com.github.paicoding.forum.api.model.enums.OperateTypeEnum;
import com.github.paicoding.forum.api.model.vo.ResVo;
import com.github.paicoding.forum.api.model.vo.constants.StatusEnum;
import com.github.paicoding.forum.api.model.vo.dynamic.DynamicPostReq;
import com.github.paicoding.forum.api.model.vo.notify.NotifyMsgEvent;
import com.github.paicoding.forum.core.common.CommonConstants;
import com.github.paicoding.forum.core.mdc.MdcDot;
import com.github.paicoding.forum.core.permission.Permission;
import com.github.paicoding.forum.core.permission.UserRole;
import com.github.paicoding.forum.core.util.JsonUtil;
import com.github.paicoding.forum.core.util.SpringUtil;
import com.github.paicoding.forum.service.article.service.CategoryService;
import com.github.paicoding.forum.service.article.service.TagService;
import com.github.paicoding.forum.service.dynamic.repository.entity.DynamicDO;
import com.github.paicoding.forum.service.dynamic.service.DynamicReadService;
import com.github.paicoding.forum.service.dynamic.service.DynamicWriteService;
import com.github.paicoding.forum.service.notify.service.RabbitmqService;
import com.github.paicoding.forum.service.user.repository.entity.UserFootDO;
import com.github.paicoding.forum.service.user.service.UserFootService;
import com.github.paicoding.forum.service.user.service.UserService;
import com.rabbitmq.client.BuiltinExchangeType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.TimeoutException;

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
    private UserFootService userFootService;
    @Autowired
    private CategoryService categoryService;
    @Autowired
    private TagService tagService;
    @Autowired
    private DynamicReadService dynamicService;
    @Autowired
    private DynamicWriteService dynamicWriteService;
    @Autowired
    private RabbitmqService rabbitmqService;
    @Autowired
    private UserService userService;

    /**
     * 收藏、点赞等相关操作
     *
     * @param dynamicId
     * @param type      取值来自于 OperateTypeEnum#code
     * @return
     */
    @Permission(role = UserRole.LOGIN)
    @GetMapping(path = "favor")
    @MdcDot(bizCode = "#dynamicId")
    public ResVo<Boolean> favor(@RequestParam("dynamicId") Long dynamicId,
                                @RequestParam("type") Integer type) throws IOException, TimeoutException {
        if (log.isDebugEnabled()){
            log.debug("开始点赞: dynamicId:{},type:{}",dynamicId,type);
        }
        OperateTypeEnum operate = OperateTypeEnum.fromCode(type);
        if (operate == OperateTypeEnum.EMPTY) {
            return ResVo.fail(StatusEnum.ILLEGAL_ARGUMENTS_MIXED, type + "非法");
        }
        // 要求动态必须存在
        DynamicDO dynamic=dynamicService.queryBasicDynamic(dynamicId);
        if (dynamic == null) {
            return ResVo.fail(StatusEnum.ILLEGAL_ARGUMENTS_MIXED, "动态不存在");
        }
        UserFootDO foot=userFootService.saveOrUpdateUserFoot(DocumentTypeEnum.DYNAMIC, dynamicId,dynamic.getUserId(),
                ReqInfoContext.getReqInfo().getUserId(),
                operate);
        // 点赞、收藏消息
        NotifyTypeEnum notifyType = OperateTypeEnum.getNotifyType(operate);
        if (notifyType.equals(NotifyTypeEnum.PRAISE) && rabbitmqService.enabled()) {
            rabbitmqService.publishMsg(
                    CommonConstants.EXCHANGE_NAME_DIRECT,
                    BuiltinExchangeType.DIRECT,
                    CommonConstants.QUERE_KEY_PRAISE,
                    JsonUtil.toStr(foot));
        } else {
            Optional.ofNullable(notifyType).ifPresent(notify -> SpringUtil.publishEvent(new NotifyMsgEvent<>(this, notify, foot)));
        }
        return ResVo.ok(true);
    }
    /**
     * 发布动态
     * @return
     */
    @Permission(role = UserRole.LOGIN)
    @PostMapping(path = "post")
    @MdcDot(bizCode = "#req.dynamicId")
    public ResVo<Long> post(@RequestBody DynamicPostReq req , HttpServletResponse response) throws IOException {
        Long id=dynamicWriteService.saveDynamic(req, ReqInfoContext.getReqInfo().getUserId());
        return ResVo.ok(id);
    }

    /**
     * 删除动态
     * @return
     */
    @Permission(role = UserRole.LOGIN)
    @RequestMapping(path = "delete")
    @MdcDot(bizCode = "#dynamicId")
    public ResVo<Boolean> delete(@RequestParam("dynamicId") Long dynamicId, HttpServletResponse response) throws IOException {
        dynamicWriteService.deleteDynamic(dynamicId, ReqInfoContext.getReqInfo().getUserId());
        return ResVo.ok(true);
    }

}
