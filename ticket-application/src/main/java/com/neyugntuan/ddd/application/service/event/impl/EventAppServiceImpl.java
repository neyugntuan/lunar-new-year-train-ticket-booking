package com.neyugntuan.ddd.application.service.event.impl;

import com.neyugntuan.ddd.application.service.event.EventAppService;
import com.neyugntuan.ddd.domain.service.impl.HiDomainServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class EventAppServiceImpl implements EventAppService {

    @Resource
    private HiDomainServiceImpl hiDomainServiceImpl;

    @Override
    public String sayHi(String who) {
        return hiDomainServiceImpl.sayHi(who);
    }
}
