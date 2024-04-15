package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TUserReservation;
import com.yanmeng.common.mapper.UserReservationMapper;
import com.yanmeng.common.base.service.UserReservationBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户预约记录表 服务层实现。
 *
 * @author admin
 * @since 2024-04-15
 */
@Service
public class UserReservationBaseServiceImpl extends ServiceImpl<UserReservationMapper, TUserReservation> implements UserReservationBaseService {

}
