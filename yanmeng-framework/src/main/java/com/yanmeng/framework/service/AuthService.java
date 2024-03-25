package com.yanmeng.framework.service;

import com.yanmeng.common.domain.Claims;
import com.yanmeng.common.domain.dto.AuthInfo;
import com.yanmeng.common.domain.dto.CaptchaDTO;
import com.yanmeng.common.domain.dto.LoginRequestDTO;
import com.yanmeng.common.domain.dto.LoginResponseDTO;
import com.yanmeng.generator.domain.entity.TUser;

/**
 * DATETIME: 2023/12/23 16:39
 * USER: admin
 **/
public interface AuthService {

    /**
     * 登录
     * @param login 登录信息对象
     * @return 登录结果对象
     */
    LoginResponseDTO login(LoginRequestDTO login);

    void register(TUser user);

    void logout(String token);

    CaptchaDTO getCaptcha();

    AuthInfo getAuthInfoByClaims(Claims claims);
}
