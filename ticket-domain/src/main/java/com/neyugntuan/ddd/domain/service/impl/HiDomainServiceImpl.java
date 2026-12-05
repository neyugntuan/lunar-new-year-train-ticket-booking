package com.neyugntuan.ddd.domain.service.impl;

import com.neyugntuan.ddd.domain.repository.HiDomainRepository;
import com.neyugntuan.ddd.domain.service.HiDomainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HiDomainServiceImpl implements HiDomainService {
    @Autowired
    private HiDomainRepository repository;

    @Override
    public String sayHi(String who) {
        return repository.sayHi(who);
    }
}
