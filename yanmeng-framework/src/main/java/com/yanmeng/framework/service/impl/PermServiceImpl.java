package com.yanmeng.framework.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.PermBaseService;
import com.yanmeng.common.base.service.RolePermBaseService;
import com.yanmeng.common.base.service.UserPermBaseService;
import com.yanmeng.common.domain.dto.AddPermRequest;
import com.yanmeng.common.domain.entity.*;
import com.yanmeng.framework.service.PermService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * DATETIME: 2024/2/7 20:10
 * USER: admin
 **/
@Service
@RequiredArgsConstructor
public class PermServiceImpl implements PermService {

    private final UserPermBaseService userPermBaseService;
    private final PermBaseService permBaseService;
    private final RolePermBaseService rolePermBaseService;

    @Override
    public Set<String> getUserPermSetByUserId(Long userId){
        List<TUserPerm> userPermList = userPermBaseService.list(new QueryWrapper().eq("user_id", userId));
        List<Integer> permList = userPermList.stream().map(TUserPerm::getPermId).toList();
        if(permList.isEmpty()) return null;
        return permBaseService.listByIds(permList).stream().map(TPerm::getPermName).collect(Collectors.toSet());
    }

    @Override
    public Set<String> getUserPermSetByRole(String role) {

        return null;
    }

    @Override
    public Set<String> getUserPermSetByRoleIdList(List<Long> roleIdList) {
        if(CollectionUtils.isEmpty(roleIdList)) return null;
        List<TRolePerm> tRolePermList = new ArrayList<>();
        roleIdList.forEach(i -> {
            tRolePermList.addAll(rolePermBaseService.list(new QueryWrapper().eq("role_id", i)));

        });
        if (CollectionUtils.isEmpty(tRolePermList)) return null;
        List<Integer> permIdList = tRolePermList.stream().map(TRolePerm::getPermId).toList();
        List<TPerm> tPermList = permBaseService.listByIds(permIdList);
        return tPermList.stream().map(TPerm::getPermName).collect(Collectors.toSet());
    }

    @Override
    public List<TPerm> list() {
        return permBaseService.list();
    }

    @Override
    public void add(AddPermRequest addPermRequest) {
        TPerm perm = BeanUtil.copyProperties(addPermRequest, TPerm.class);
        perm.setStatus("1");
        perm.setDelFlag("0");
        perm.setCreateTime(LocalDateTime.now());
        perm.setCreateBy(1001L);
        permBaseService.save(perm);
    }

    @Override
    public boolean deleteById(Integer id) {
        return permBaseService.removeById(id);
    }

    @Override
    public TPerm getById(Integer id) {
        return permBaseService.getById(id);
    }

    @Override
    public boolean update(TPerm tPerm) {
        return permBaseService.update(tPerm, new QueryWrapper().eq("perm_id", tPerm.getPermId()));
    }

}
