package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.framework.service.LoginUserService;
import com.yanmeng.framework.service.PermService;
import com.yanmeng.framework.service.RoleService;
import com.yanmeng.generator.base.service.UserBaseService;
import com.yanmeng.generator.domain.entity.TUser;
import com.yanmeng.security.domain.model.LoginUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * DATETIME: 2024/2/7 21:25
 * USER: admin
 **/
@Service
@Slf4j
public class LoginUserServiceImpl implements LoginUserService {

    private final UserBaseService userbaseService;
    private final PermService permService;
    private final RoleService roleService;

    @Override
    public LoginUser getLoginUserByUsername(String username) {
        TUser user = userbaseService.getOne(new QueryWrapper().eq("username", username));
        if(ObjectUtils.isEmpty(user)) throw new GlobalException(Status.USERNOTFOUND);

        Set<String> permSet = new HashSet<>();
        Set<String> permTmp1 = permService.getUserPermSetByUserId(user.getUserId());
        if(!CollectionUtils.isEmpty(permTmp1)) permSet.addAll(permTmp1);
        List<Long> roleIdList = roleService.getRoleIdByUserId(user.getUserId());
        Set<String> roleSet = roleService.getRoleSetByRoleId(roleIdList);
        Set<String> permTmp2 = permService.getUserPermSetByRoleIdList(roleIdList);
        if(!CollectionUtils.isEmpty(permTmp2)) permSet.addAll(permTmp2);
        return new LoginUser(user.getUserId(), permSet, roleSet, user);
    }

    @Autowired
    public LoginUserServiceImpl(UserBaseService userbaseService, PermService permService, RoleService roleService) {
        this.userbaseService = userbaseService;
        this.permService = permService;
        this.roleService = roleService;
    }
}
