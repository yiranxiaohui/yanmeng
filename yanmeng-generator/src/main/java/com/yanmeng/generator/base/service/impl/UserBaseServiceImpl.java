package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TUser;
import com.yanmeng.generator.mapper.UserMapper;
import com.yanmeng.generator.base.service.UserBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户表 服务层实现。
 *
 * @author admin
 * @since 2024-04-02
 */
@Service
public class UserBaseServiceImpl extends ServiceImpl<UserMapper, TUser> implements UserBaseService {

}
