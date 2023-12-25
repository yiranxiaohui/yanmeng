package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.entity.bo.UserReservationBO;
import com.yanmeng.generator.mapper.UserReservationMapper;
import com.yanmeng.generator.base.service.UserReservationBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户预约记录表 服务层实现。
 *
 * @author admin
 * @since 2023-12-25
 */
@Service
public class UserReservationBaseServiceImpl extends ServiceImpl<UserReservationMapper, UserReservationBO> implements UserReservationBaseService {

}
