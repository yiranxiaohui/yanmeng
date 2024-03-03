package com.yanmeng.framework.service;

import com.yanmeng.common.domain.dto.Login;
import com.yanmeng.generator.domain.entity.TUser;

/**
 * DATETIME: 2023/12/23 16:39
 * USER: admin
 **/
public interface AuthService {

    /**
     * 登录
     * @return
     */
    String login(Login login);

    void register(TUser user);

    void logout(String token);
}
