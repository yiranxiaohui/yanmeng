package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TUser;
import com.yanmeng.common.base.mapper.UserBaseMapper;
import com.yanmeng.common.base.service.UserBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户表 服务层实现。
 *
 * @author admin
 * @since 2024-08-17
 */
@Service
public class UserBaseServiceImpl extends ServiceImpl<UserBaseMapper, TUser> implements UserBaseService {

}
