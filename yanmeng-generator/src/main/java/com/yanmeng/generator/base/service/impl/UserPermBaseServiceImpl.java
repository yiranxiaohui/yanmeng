package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TUserPerm;
import com.yanmeng.generator.mapper.UserPermMapper;
import com.yanmeng.generator.base.service.UserPermBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户权限表 服务层实现。
 *
 * @author admin
 * @since 2024-02-07
 */
@Service
public class UserPermBaseServiceImpl extends ServiceImpl<UserPermMapper, TUserPerm> implements UserPermBaseService {

}
