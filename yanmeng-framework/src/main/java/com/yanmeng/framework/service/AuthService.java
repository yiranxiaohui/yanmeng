package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.LoginDTO;
import com.yanmeng.generator.domain.entity.TUser;
import com.yanmeng.security.domain.model.LoginUser;

/**
 * DATETIME: 2023/12/23 16:39
 * USER: admin
 **/
public interface AuthService {

    /**
     * 登录
     * @return login
     */
    LoginDTO login(LoginDTO login);

    void register(TUser user);

    void logout(String token);
}
