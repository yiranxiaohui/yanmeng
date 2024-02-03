package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.entity.bo.RolePermBO;
import com.yanmeng.generator.mapper.RolePermMapper;
import com.yanmeng.generator.base.service.RolePermBaseService;
import org.springframework.stereotype.Service;

/**
 * 角色权限表 服务层实现。
 *
 * @author admin
 * @since 2024-02-01
 */
@Service
public class RolePermBaseServiceImpl extends ServiceImpl<RolePermMapper, RolePermBO> implements RolePermBaseService {

}
