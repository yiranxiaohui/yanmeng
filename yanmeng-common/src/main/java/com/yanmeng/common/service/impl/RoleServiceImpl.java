package com.yanmeng.common.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.entity.bo.RoleBO;
import com.yanmeng.common.mapper.RoleMapper;
import com.yanmeng.common.service.RoleService;
import org.springframework.stereotype.Service;

/**
 * 角色表 服务层实现。
 *
 * @author admin
 * @since 2023-12-23
 */
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, RoleBO> implements RoleService {

}
