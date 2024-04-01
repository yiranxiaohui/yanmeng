package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.framework.service.SeatService;
import com.yanmeng.generator.base.service.ReservationLogBaseService;
import com.yanmeng.generator.base.service.UserReservationBaseService;
import com.yanmeng.generator.domain.entity.TReservationLog;
import com.yanmeng.generator.domain.entity.TUserReservation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.Collections;
import java.util.List;

/**
 * DATETIME: 2023/12/23 17:28
 * USER: admin
 **/
@Service
public class SeatServiceImpl implements SeatService {
    private final UserReservationBaseService userReservationService;
    private final ReservationLogBaseService reservationLogService;

    @Override
    public List<TReservationLog> getReservationLogList(Long userId) {
        List<TUserReservation> reservationList = userReservationService.list(new QueryWrapper().eq("user_id", userId));
        if(CollectionUtils.isEmpty(reservationList)) return null;
        Collections.reverse(reservationList);
        List<Integer> reservationIdList = reservationList.stream().map(TUserReservation::getReservationId).toList();
        return reservationLogService.listByIds(reservationIdList);
    }

    @Autowired
    public SeatServiceImpl(UserReservationBaseService userReservationService, ReservationLogBaseService reservationLogService) {
        this.userReservationService = userReservationService;
        this.reservationLogService = reservationLogService;
    }
}
