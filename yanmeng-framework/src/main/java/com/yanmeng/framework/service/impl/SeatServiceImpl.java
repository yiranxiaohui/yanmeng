package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.ReservationLogBaseService;
import com.yanmeng.common.base.service.UserReservationBaseService;
import com.yanmeng.framework.service.SeatService;
import com.yanmeng.common.domain.entity.TReservationLog;
import com.yanmeng.common.domain.entity.TUserReservation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.Collections;
import java.util.List;

/**
 * DATETIME: 2023/12/23 17:28
 * USER: admin
 **/
@Service
@RequiredArgsConstructor
public class SeatServiceImpl implements SeatService {
    private final UserReservationBaseService userReservationBaseService;
    private final ReservationLogBaseService reservationLogBaseService;

    @Override
    public List<TReservationLog> getReservationLogList(Long userId) {
        List<TUserReservation> reservationList = userReservationBaseService.list(new QueryWrapper().eq("user_id", userId));
        if(CollectionUtils.isEmpty(reservationList)) return null;
        Collections.reverse(reservationList);
        List<Integer> reservationIdList = reservationList.stream().map(TUserReservation::getReservationId).toList();
        return reservationLogBaseService.listByIds(reservationIdList);
    }
}
