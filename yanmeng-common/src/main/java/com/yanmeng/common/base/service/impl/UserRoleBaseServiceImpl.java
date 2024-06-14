package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TUserRole;
import com.yanmeng.common.base.mapper.UserRoleBaseMapper;
import com.yanmeng.common.base.service.UserRoleBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户角色表 服务层实现。
 *
 * @author admin
 * @since 2024-06-14
 */
@Service
public class UserRoleBaseServiceImpl extends ServiceImpl<UserRoleBaseMapper, TUserRole> implements UserRoleBaseService {

}
