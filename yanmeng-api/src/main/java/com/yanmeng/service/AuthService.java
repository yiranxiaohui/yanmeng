package com.yanmeng.service;

import com.yanmeng.common.entity.dto.LoginDTO;
import com.yanmeng.generator.entity.bo.UserBO;

/**
 * DATETIME: 2023/12/23 16:39
 * USER: admin
 **/
public interface AuthService {

    /**
     * 登录
     * @return
     */
    String login(LoginDTO loginDTO);


    void register(UserBO user);

    void logout(String token);
}
