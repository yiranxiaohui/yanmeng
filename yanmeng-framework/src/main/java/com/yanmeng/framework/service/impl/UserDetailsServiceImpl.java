package com.yanmeng.framework.service.impl;

import com.yanmeng.common.domain.Status;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.framework.service.LoginUserService;
import com.yanmeng.security.domain.model.LoginUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

/**
 * DATETIME: 2024/2/2 12:14
 * USER: admin
 **/
@Service
@Slf4j
public class UserDetailsServiceImpl implements UserDetailsService {
    private final LoginUserService loginUserService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        LoginUser loginUser = loginUserService.getLoginUserByUsername(username);
        if(ObjectUtils.isEmpty(loginUser)){
            log.info("登录用户：{} 不存在。", username);
            throw new GlobalException(Status.LOGINERROR);
        } else if ("1".equals(loginUser.getTUser().getDelFlag())){
            log.info("登录用户：{} 已被删除。", username);
            throw new GlobalException(Status.LOGINUSERISDELETED);
        } else if ("1".equals(loginUser.getTUser().getStatus())){
            log.info("登录用户：{} 已被停用。", username);
            throw new GlobalException(Status.LOGINUSERISDEACTIVATED);
        }
        loginUser.setLoginTime(System.currentTimeMillis());
        return loginUser;
    }

    @Autowired
    public UserDetailsServiceImpl(LoginUserService loginUserService) {
        this.loginUserService = loginUserService;
    }
}
