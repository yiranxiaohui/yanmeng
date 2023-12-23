package com.yanmeng.common.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.entity.bo.UserReservationBO;
import com.yanmeng.common.mapper.UserReservationMapper;
import com.yanmeng.common.service.UserReservationService;
import org.springframework.stereotype.Service;

/**
 * 用户预约记录表 服务层实现。
 *
 * @author admin
 * @since 2023-12-23
 */
@Service
public class UserReservationServiceImpl extends ServiceImpl<UserReservationMapper, UserReservationBO> implements UserReservationService {

}
