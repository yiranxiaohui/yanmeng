package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.generator.base.service.RoleBaseService;
import com.yanmeng.generator.base.service.UserRoleBaseService;
import com.yanmeng.generator.domain.entity.TRole;
import com.yanmeng.generator.domain.entity.TUserRole;
import com.yanmeng.framework.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * DATETIME: 2024/2/7 20:25
 * USER: admin
 **/
@Service
public class RoleServiceImpl implements RoleService {

    private final UserRoleBaseService userRoleBaseService;

    private final RoleBaseService roleBaseService;

    @Override
    public Set<String> getUserRoleSetByUserId(Long userId) {
        List<TUserRole> userRoleList = userRoleBaseService.list(new QueryWrapper().eq("user_id", userId));
        List<Long> roleIdList = userRoleList.stream().map(TUserRole::getRoleId).toList();
        List<TRole> roleList = roleBaseService.listByIds(roleIdList);
        return roleList.stream().map(TRole::getRoleName).collect(Collectors.toSet());
    }

    @Autowired
    public RoleServiceImpl(UserRoleBaseService userRoleBaseService, RoleBaseService roleBaseService) {
        this.userRoleBaseService = userRoleBaseService;
        this.roleBaseService = roleBaseService;
    }
}
