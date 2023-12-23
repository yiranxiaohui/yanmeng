package com.yanmeng.common.service;

import com.yanmeng.common.entity.bo.ReservationLogBO;

import java.util.List;

/**
 * DATETIME: 2023/12/23 17:28
 * USER: admin
 **/
public interface SeatService {

    List<ReservationLogBO> getReservationLogList(Long userId);
}
