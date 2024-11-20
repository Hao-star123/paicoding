package com.github.paicoding.forum.service.dynamic.service;

import com.github.paicoding.forum.service.dynamic.repository.entity.DynamicDO;

public interface DynamicReadService {
    /**
     * 查询基础的动态信息
     *
     * @param dynamicId
     * @return
     */
    DynamicDO queryBasicDynamic(Long dynamicId);
}
