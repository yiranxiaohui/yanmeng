package com.yanmeng.framework.service;

import com.yanmeng.common.domain.entity.TReservationLog;

import java.util.List;

/**
 * DATETIME: 2023/12/23 17:28
 * USER: admin
 **/
public interface SeatService {

    List<TReservationLog> getReservationLogList(Long userId);
}
