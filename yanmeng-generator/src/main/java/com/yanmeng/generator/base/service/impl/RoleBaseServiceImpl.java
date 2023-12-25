package com.yanmeng.generator.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.generator.entity.bo.RoleBO;
import com.yanmeng.generator.mapper.RoleMapper;
import com.yanmeng.generator.base.service.RoleBaseService;
import org.springframework.stereotype.Service;

/**
 * 角色表 服务层实现。
 *
 * @author admin
 * @since 2023-12-25
 */
@Service
public class RoleBaseServiceImpl extends ServiceImpl<RoleMapper, RoleBO> implements RoleBaseService {

}
