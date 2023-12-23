package com.yanmeng.common.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yanmeng.common.entity.bo.RolePermBO;
import com.yanmeng.common.mapper.RolePermMapper;
import com.yanmeng.common.service.RolePermService;
import org.springframework.stereotype.Service;

/**
 * 角色权限表 服务层实现。
 *
 * @author admin
 * @since 2023-12-23
 */
@Service
public class RolePermServiceImpl extends ServiceImpl<RolePermMapper, RolePermBO> implements RolePermService {

}
