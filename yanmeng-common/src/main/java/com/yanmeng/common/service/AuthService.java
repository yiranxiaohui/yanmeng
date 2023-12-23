package com.yanmeng.common.service;

import com.yanmeng.common.entity.bo.UserBO;
import com.yanmeng.common.entity.dto.LoginDTO;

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

    void register(UserBO userBO);

    void logout(String token);
}
