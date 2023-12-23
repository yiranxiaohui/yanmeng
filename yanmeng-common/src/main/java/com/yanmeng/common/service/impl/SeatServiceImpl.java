package com.yanmeng.common.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.entity.bo.ReservationLogBO;
import com.yanmeng.common.entity.bo.UserReservationBO;
import com.yanmeng.common.service.ReservationLogService;
import com.yanmeng.common.service.SeatService;
import com.yanmeng.common.service.UserReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * DATETIME: 2023/12/23 17:28
 * USER: admin
 **/
@Service
public class SeatServiceImpl implements SeatService {
    private final UserReservationService userReservationService;
    private final ReservationLogService reservationLogService;

    @Override
    public List<ReservationLogBO> getReservationLogList(Long userId) {
        List<UserReservationBO> reservationList = userReservationService.list(new QueryWrapper().eq("user_id", userId));
        Collections.reverse(reservationList);
        List<Integer> reservationIdList = reservationList.stream().map(UserReservationBO::getReservationId).toList();
        List<ReservationLogBO> reservationLogList = reservationLogService.listByIds(reservationIdList);
        return reservationLogList;
    }

    @Autowired
    public SeatServiceImpl(UserReservationService userReservationService, ReservationLogService reservationLogService) {
        this.userReservationService = userReservationService;
        this.reservationLogService = reservationLogService;
    }
}
