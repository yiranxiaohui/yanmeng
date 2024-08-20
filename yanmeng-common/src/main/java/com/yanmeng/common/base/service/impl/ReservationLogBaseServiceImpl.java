package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TReservationLog;
import com.yanmeng.common.base.mapper.ReservationLogBaseMapper;
import com.yanmeng.common.base.service.ReservationLogBaseService;
import org.springframework.stereotype.Service;

/**
 * 预约记录表 服务层实现。
 *
 * @author admin
 * @since 2024-08-19
 */
@Service
public class ReservationLogBaseServiceImpl extends ServiceImpl<ReservationLogBaseMapper, TReservationLog> implements ReservationLogBaseService {

}
