package com.yanmeng.common.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.entity.bo.ReservationLogBO;
import com.yanmeng.common.mapper.ReservationLogMapper;
import com.yanmeng.common.service.ReservationLogService;
import org.springframework.stereotype.Service;

/**
 * 预约记录表 服务层实现。
 *
 * @author admin
 * @since 2023-12-23
 */
@Service
public class ReservationLogServiceImpl extends ServiceImpl<ReservationLogMapper, ReservationLogBO> implements ReservationLogService {

}
