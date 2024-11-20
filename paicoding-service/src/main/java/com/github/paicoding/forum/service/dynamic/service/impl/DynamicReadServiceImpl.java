package com.github.paicoding.forum.service.dynamic.service.impl;

import com.github.paicoding.forum.service.dynamic.repository.dao.DynamicDao;
import com.github.paicoding.forum.service.dynamic.repository.entity.DynamicDO;
import com.github.paicoding.forum.service.dynamic.service.DynamicReadService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class DynamicReadServiceImpl implements DynamicReadService {
    @Autowired
    private DynamicDao dynamicDao;
    @Override
    public DynamicDO queryBasicDynamic(Long dynamicId) {
        return dynamicDao.getById(dynamicId);
    }
}
