package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.entity.bo.ReservationLogBO;
import com.yanmeng.generator.mapper.ReservationLogMapper;
import com.yanmeng.generator.base.service.ReservationLogBaseService;
import org.springframework.stereotype.Service;

/**
 * 预约记录表 服务层实现。
 *
 * @author admin
 * @since 2024-02-01
 */
@Service
public class ReservationLogBaseServiceImpl extends ServiceImpl<ReservationLogMapper, ReservationLogBO> implements ReservationLogBaseService {

}
