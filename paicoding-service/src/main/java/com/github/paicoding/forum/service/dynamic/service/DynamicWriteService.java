package com.github.paicoding.forum.service.dynamic.service;


import com.github.paicoding.forum.api.model.vo.dynamic.DynamicPostReq;

public interface DynamicWriteService {
    /**
     * 保存or更新动态
     *
     * @param req    上传的动态体
     * @param author 作者
     * @return 返回动态主键
     */
    Long saveDynamic(DynamicPostReq req, Long author);
}
