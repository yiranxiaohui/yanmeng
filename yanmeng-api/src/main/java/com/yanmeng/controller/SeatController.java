package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.framework.service.SeatService;
import com.yanmeng.generator.domain.entity.TReservationLog;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

/**
 * DATETIME: 2023/12/19 18:37
 * USER: admin
 **/
@RequestMapping("/seat")
@RestController
@Tag(name = "座位接口")
public class SeatController {
    private final SeatService seatService;

    /**
     * 获取最近三个预约记录
     * @param request
     * @return
     */
    @GetMapping("/lately")
    public Result<List<TReservationLog>> getLatelyReservation(HttpServletRequest request){
        Long userId = (Long) request.getAttribute("userId");
        List<TReservationLog> reservationLogList = seatService.getReservationLogList(userId);
        // 获取前三个数据
        if(CollectionUtils.isEmpty(reservationLogList)) return Result.ok(Status.SUCCESS);
        return Result.ok(Status.SUCCESS, reservationLogList.stream().limit(3).collect(Collectors.toList()));
    }

    @Autowired
    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

}
