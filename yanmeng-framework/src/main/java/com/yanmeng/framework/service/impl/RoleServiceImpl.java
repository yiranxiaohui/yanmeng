package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.RoleBaseService;
import com.yanmeng.common.base.service.UserRoleBaseService;
import com.yanmeng.common.domain.dto.RoleOption;
import com.yanmeng.common.domain.entity.TRole;
import com.yanmeng.common.domain.entity.TUserRole;
import com.yanmeng.framework.domain.dto.RolePermDTO;
import com.yanmeng.framework.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * DATETIME: 2024/2/7 20:25
 * USER: admin
 **/
@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final UserRoleBaseService userRoleBaseService;

    private final RoleBaseService roleBaseService;

    @Override
    public Set<String> getUserRoleSetByUserId(Long userId) {
        List<Long> roleIdList = getRoleIdByUserId(userId);
        return getRoleSetByRoleId(roleIdList);
    }

    @Override
    public List<Long> getRoleIdByUserId(Long userId) {
        if(userId == null) return null;
        List<TUserRole> userRoleList = userRoleBaseService.list(new QueryWrapper().eq("user_id", userId));
        if(userRoleList.isEmpty()) return null;
        return userRoleList.stream().map(TUserRole::getRoleId).toList();
    }

    @Override
    public Set<String> getRoleSetByRoleId(List<Long> roleIdList) {
        if(roleIdList == null || roleIdList.isEmpty()) return null;
        List<TRole> roleList = roleBaseService.listByIds(roleIdList);
        if(roleList.isEmpty()) return null;
        return roleList.stream().map(TRole::getCode).collect(Collectors.toSet());
    }

    @Override
    @Transactional
    public void setRoleToUser(Long userId) {
        TRole role = roleBaseService.getOne(new QueryWrapper().eq("code", "USER"));
        boolean save = userRoleBaseService.save(TUserRole.builder().userId(userId).roleId(role.getId()).build());
        if(!save) throw new RuntimeException();
    }

    @Override
    public List<RoleOption> getRoleOptions() {
        List<RoleOption> roleOptionList = new ArrayList<>();
        List<TRole> list = roleBaseService.list();
        list.forEach(i -> {
            roleOptionList.add(RoleOption.builder().label(i.getName()).value(i.getId()).build());
        });
        return roleOptionList;
    }

    @Override
    public boolean updateRole(Long userId, String role) {
        QueryWrapper wrapper = new QueryWrapper().eq("user_id", userId);
        TUserRole userRole = userRoleBaseService.getOne(wrapper);
        if(userRole == null) return false;
        userRole.setRoleId(roleBaseService.getOne(new QueryWrapper().eq("code", role)).getId());
        userRoleBaseService.update(userRole, wrapper);
        return true;
    }

    @Override
    public void addRolePerm(RolePermDTO rolePerm) {

    }


}
