package com.yanmeng.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.domain.entity.TRole;
import com.yanmeng.common.base.mapper.RoleBaseMapper;
import com.yanmeng.common.base.service.RoleBaseService;
import org.springframework.stereotype.Service;

/**
 * 角色表 服务层实现。
 *
 * @author admin
 * @since 2024-06-26
 */
@Service
public class RoleBaseServiceImpl extends ServiceImpl<RoleBaseMapper, TRole> implements RoleBaseService {

}
