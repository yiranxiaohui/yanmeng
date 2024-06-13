package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TRole;
import com.yanmeng.common.base.mapper.RoleMapper;
import com.yanmeng.common.base.service.RoleBaseService;
import org.springframework.stereotype.Service;

/**
 * 角色表 服务层实现。
 *
 * @author admin
 * @since 2024-06-13
 */
@Service
public class RoleBaseServiceImpl extends ServiceImpl<RoleMapper, TRole> implements RoleBaseService {

}
