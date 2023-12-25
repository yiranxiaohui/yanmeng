package com.yanmeng.service;

import com.yanmeng.generator.entity.bo.ReservationLogBO;

import java.util.List;

/**
 * DATETIME: 2023/12/23 17:28
 * USER: admin
 **/
public interface SeatService {

    List<ReservationLogBO> getReservationLogList(Long userId);
}
