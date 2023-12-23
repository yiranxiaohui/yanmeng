package com.yanmeng.common.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.entity.bo.UserRoleBO;
import com.yanmeng.common.mapper.UserRoleMapper;
import com.yanmeng.common.service.UserRoleService;
import org.springframework.stereotype.Service;

/**
 * 用户角色表 服务层实现。
 *
 * @author admin
 * @since 2023-12-23
 */
@Service
public class UserRoleServiceImpl extends ServiceImpl<UserRoleMapper, UserRoleBO> implements UserRoleService {

}
