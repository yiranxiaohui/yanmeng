package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.domain.entity.TRole;
import com.yanmeng.generator.mapper.RoleMapper;
import com.yanmeng.generator.base.service.RoleBaseService;
import org.springframework.stereotype.Service;

/**
 * 角色表 服务层实现。
 *
 * @author admin
 * @since 2024-04-02
 */
@Service
public class RoleBaseServiceImpl extends ServiceImpl<RoleMapper, TRole> implements RoleBaseService {

}
