package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.generator.base.service.PermBaseService;
import com.yanmeng.generator.base.service.UserPermBaseService;
import com.yanmeng.generator.domain.entity.TPerm;
import com.yanmeng.generator.domain.entity.TUserPerm;
import com.yanmeng.framework.service.PermService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * DATETIME: 2024/2/7 20:10
 * USER: admin
 **/
@Service
public class PermServiceImpl implements PermService {

    private final UserPermBaseService userPermBaseService;

    private final PermBaseService permBaseService;

    @Override
    public Set<String> getUserPermSetByUserId(Long userId){
        List<TUserPerm> userPermList = userPermBaseService.list(new QueryWrapper().eq("user_id", userId));
        List<Long> permList = userPermList.stream().map(TUserPerm::getPermId).toList();
        return permBaseService.listByIds(permList).stream().map(TPerm::getPath).collect(Collectors.toSet());
    }

    @Autowired
    public PermServiceImpl(UserPermBaseService userPermBaseService, PermBaseService permBaseService) {
        this.userPermBaseService = userPermBaseService;
        this.permBaseService = permBaseService;
    }
}
