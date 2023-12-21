package com.yiran.yanmeng.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yiran.yanmeng.entity.TReservationLog;
import com.yiran.yanmeng.entity.TUserReservation;
import com.yiran.yanmeng.response.Result;
import com.yiran.yanmeng.service.TReservationLogService;
import com.yiran.yanmeng.service.TUserReservationService;
import jakarta.servlet.ServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DATETIME: 2023/12/19 18:37
 * USER: admin
 **/
@RequestMapping("/seat")
@RestController
public class SeatController {

    private final TUserReservationService tUserReservationService;
    private final TReservationLogService tReservationLogService;

    /**
     * 获取最近三个预约记录
     * @param request
     * @return
     */
    @GetMapping("/lately")
    public Result<List<TReservationLog>> getLatelyReservation(ServletRequest request){
        Long userId = (Long) request.getAttribute("userId");
        List<TUserReservation> reservationList = tUserReservationService.list(new QueryWrapper<TUserReservation>().eq("user_id", userId));
        Collections.reverse(reservationList);
        List<Integer> reservationIdList = reservationList.stream().map(TUserReservation::getReservationId).toList();
        List<TReservationLog> reservationLogList = tReservationLogService.listByIds(reservationIdList);
        // 获取前三个数据
        return Result.ok("获取成功！", reservationLogList.stream().limit(3).collect(Collectors.toList()));
    }


    @Autowired
    public SeatController(TUserReservationService tUserReservationService, TReservationLogService tReservationLogService) {
        this.tUserReservationService = tUserReservationService;
        this.tReservationLogService = tReservationLogService;
    }
}
