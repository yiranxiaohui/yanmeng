package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TRolePerm;
import com.yanmeng.common.base.mapper.RolePermBaseMapper;
import com.yanmeng.common.base.service.RolePermBaseService;
import org.springframework.stereotype.Service;

/**
 * 角色权限表 服务层实现。
 *
 * @author admin
 * @since 2024-07-29
 */
@Service
public class RolePermBaseServiceImpl extends ServiceImpl<RolePermBaseMapper, TRolePerm> implements RolePermBaseService {

}
