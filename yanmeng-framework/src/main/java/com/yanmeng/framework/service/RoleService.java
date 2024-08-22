package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.RoleOption;
import com.yanmeng.framework.domain.dto.RolePermDTO;

import java.util.List;
import java.util.Set;

/**
 * DATETIME: 2024/2/7 20:25
 * USER: admin
 **/
public interface RoleService {


    /**
     * 根据用户ID，获取用户角色集合
     *
     * @param userId 用户ID
     * @return 用户角色集合
     */
    Set<String> getUserRoleSetByUserId(Long userId);

    List<Long> getRoleIdByUserId(Long userId);

    Set<String> getRoleSetByRoleId(List<Long> roleIdList);

    void setRoleToUser(Long userId);

    List<RoleOption> getRoleOptions();

    boolean updateRole(Long userId, String role);

    void addRolePerm(RolePermDTO rolePerm);
}
