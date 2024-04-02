package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TUserRole;
import com.yanmeng.generator.mapper.UserRoleMapper;
import com.yanmeng.generator.base.service.UserRoleBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户角色表 服务层实现。
 *
 * @author admin
 * @since 2024-04-02
 */
@Service
public class UserRoleBaseServiceImpl extends ServiceImpl<UserRoleMapper, TUserRole> implements UserRoleBaseService {

}
