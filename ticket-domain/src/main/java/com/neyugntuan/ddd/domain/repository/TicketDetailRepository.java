package com.neyugntuan.ddd.domain.repository;

import com.neyugntuan.ddd.domain.model.entity.TicketDetail;

import java.util.Optional;

public interface TicketDetailRepository {

    Optional<TicketDetail> findById(Long id);
}