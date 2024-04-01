package com.yanmeng.framework.service.impl;

import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.LineCaptcha;
import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.IdUtil;
import com.alibaba.fastjson2.JSON;
import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.constant.Constants;
import com.yanmeng.common.domain.Claims;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.*;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.CaptchaUtils;
import com.yanmeng.common.utils.PasswordUtils;
import com.yanmeng.common.utils.RedisUtils;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.service.AuthService;
import com.yanmeng.framework.service.RoleService;
import com.yanmeng.framework.service.UserService;
import com.yanmeng.generator.base.service.UserBaseService;
import com.yanmeng.generator.domain.entity.TUser;
import com.yanmeng.security.domain.model.LoginUser;
import com.yanmeng.security.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * DATETIME: 2023/12/23 16:39
 * USER: admin
 **/
@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {
    private final UserService userService;
    private final RoleService roleService;
    private final SnowflakeUtils snowflakeUtils;
    private final HttpServletRequest request;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;
    private final RedisUtils redisUtils;
    private final CaptchaUtils captchaUtils;

    @Override
    public LoginResponseDTO login(LoginRequestDTO login) {
        captchaUtils.verifyCaptcha(login.getCaptcha());
        // 获取authentication对象
        Authentication authentication;
        authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(login.getUsername(), login.getPassword()));
        // 提取出用户凭证
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        if(ObjectUtils.isEmpty(loginUser)) return null;
        // 构建出Token
        loginUser.setIpAddr(request.getLocalAddr());

        return jwtUtils.getLoginResponse(loginUser);
    }

    @Override
    @Transactional
    public void register(RegisterRequest register) {
        captchaUtils.verifyCaptcha(register.getCaptcha());
        String jsonString = JSON.toJSONString(register);
        TUser user = JSON.parseObject(jsonString, TUser.class);
        if(null == user.getUsername() && null == user.getPassword()) throw new GlobalException(Status.USERPARAMERROR);
        TUser temp = userService.getUserInfoByUsername(user.getUsername());
        // 检查用户是否存在
        if(!ObjectUtils.isEmpty(temp)) throw new GlobalException(Status.USERALREADYFOUND);
        // 利用雪花算法，生成分布式ID
        long id = snowflakeUtils.nextId();
        try {
            user.setUserId(id);
            // 设置用户加密后的密码
            user.setPassword(PasswordUtils.encrypt(user.getPassword()));
            // 设置用户盐值
            user.setSalt(PasswordUtils.getSalt(user.getPassword()));
            // 设置用户创建时间
            user.setCreateTime(LocalDateTime.now());
            // 设置用户默认头像
            user.setAvatar("http://yanmeng.huinao.top:19000/yanmeng/avatar/psc.jpg");
        }catch (Exception e){
            throw new GlobalException(Status.USERPARAMERROR);
        }
        // 保存用户信息
        userService.saveUserInfo(user);
        // 设置用户角色为USER
        roleService.setRoleToUser(user.getUserId());
    }

    @Override
    public void logout(String token) {
        if(StringUtils.hasLength(token)){
            String tokenKey = jwtUtils.getTokenKey(token);
            redisUtils.deleteObject(tokenKey);
        }
    }

    @Override
    public Captcha getCaptcha() {
        return captchaUtils.getCaptcha();
    }

    @Override
    public AuthInfo getAuthInfoByClaims(Claims claims) {
        String jsonString = JSON.toJSONString(claims);
        AuthInfo authInfo = JSON.parseObject(jsonString, AuthInfo.class);
        Map<String, String> map =  userService.getAvatarAndNicknameByUserId(authInfo.getUserId());
        authInfo.setNickname(map.get("nickname"));
        authInfo.setAvatar(map.get("avatar"));
        return authInfo;
    }
}
