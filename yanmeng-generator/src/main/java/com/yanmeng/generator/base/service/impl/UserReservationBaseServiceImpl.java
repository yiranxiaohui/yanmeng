package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TUserReservation;
import com.yanmeng.generator.mapper.UserReservationMapper;
import com.yanmeng.generator.base.service.UserReservationBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户预约记录表 服务层实现。
 *
 * @author admin
 * @since 2024-03-06
 */
@Service
public class UserReservationBaseServiceImpl extends ServiceImpl<UserReservationMapper, TUserReservation> implements UserReservationBaseService {

}
