package com.neyugntuan.ddd.domain.service;

import com.neyugntuan.ddd.domain.model.entity.TicketDetail;

public interface TicketDetailDomainService {

    TicketDetail getTicketDetailById(Long ticketId);
}
