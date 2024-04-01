package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TRolePerm;
import com.yanmeng.generator.mapper.RolePermMapper;
import com.yanmeng.generator.base.service.RolePermBaseService;
import org.springframework.stereotype.Service;

/**
 * 角色权限表 服务层实现。
 *
 * @author admin
 * @since 2024-03-31
 */
@Service
public class RolePermBaseServiceImpl extends ServiceImpl<RolePermMapper, TRolePerm> implements RolePermBaseService {

}
