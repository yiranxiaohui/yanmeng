package com.yanmeng.framework.service;

import com.mybatisflex.core.service.IService;
import com.yanmeng.common.domain.dto.AddPermRequest;
import com.yanmeng.common.domain.entity.TPerm;

import java.util.List;
import java.util.Set;

/**
 * DATETIME: 2024/2/7 20:10
 * USER: admin
 **/
public interface PermService{
    /**
     * 根据用户ID，获取用户权限集合
     * @param userId 用户ID
     * @return 用户权限集合
     */
    Set<String> getUserPermSetByUserId(Long userId);

    Set<String> getUserPermSetByRole(String role);

    Set<String> getUserPermSetByRoleIdList(List<Long> roleIdList);

    List<TPerm> list();

    void add(AddPermRequest addPermRequest);

    boolean deleteById(Integer id);

    TPerm getById(Integer id);

    boolean update(TPerm tPerm);
}
