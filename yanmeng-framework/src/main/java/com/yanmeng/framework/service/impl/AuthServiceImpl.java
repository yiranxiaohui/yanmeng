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
import com.yanmeng.common.domain.dto.AuthInfo;
import com.yanmeng.common.domain.dto.CaptchaDTO;
import com.yanmeng.common.domain.dto.LoginRequestDTO;
import com.yanmeng.common.domain.dto.LoginResponseDTO;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.PasswordUtils;
import com.yanmeng.common.utils.RedisUtils;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.service.AuthService;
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
    private final SnowflakeUtils snowflakeUtils;
    private final HttpServletRequest request;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;
    private final RedisUtils redisUtils;

    @Override
    public LoginResponseDTO login(LoginRequestDTO login) {
        String captchaCode = login.getCaptchaCode();
        String captchaKey = login.getCaptchaKey();
        if(StringUtils.hasLength(captchaCode) && StringUtils.hasLength(captchaKey)){
            String captchaVerifyCode = (String) redisUtils.getCacheObject(Constants.CAPTCHA + captchaKey);
            // 校验验证码
            if(StringUtils.hasLength(captchaVerifyCode)){
                captchaCode = captchaCode.toLowerCase();
                System.out.println("captchaCode = " + captchaCode);
                System.out.println("captchaVerifyCode = " + captchaVerifyCode);
                if(!captchaVerifyCode.equalsIgnoreCase(captchaCode)){
                    throw new GlobalException(Status.CAPTCHAERROR, log);
                }
            }else throw new GlobalException(Status.CAPTCHAOVERDUE, log);
        }
        // 获取authentication对象
        Authentication authentication;
//        try {
        authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(login.getUsername(), login.getPassword()));
//        } catch (Exception e){
//            System.out.println("e = " + e);
//            throw new GlobalException(Status.LOGINERROR);
//        }
//        System.out.println("authentication = " + authentication);
        // 提取出用户凭证
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        if(ObjectUtils.isEmpty(loginUser)) return null;
        // 构建出Token
        loginUser.setIpAddr(request.getLocalAddr());

        return jwtUtils.getLoginResponse(loginUser);
    }

    @Override
    public void register(TUser user) {
        if(null == user.getUsername() && null == user.getPassword()) throw new GlobalException(Status.USERPARAMERROR);
        TUser temp = userService.getUserInfoByUsername(user.getUsername());
        // 检查用户是否存在
        if(null != temp) throw new GlobalException(Status.USERALREADYFOUND);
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
        }catch (Exception e){
            throw new GlobalException(Status.USERPARAMERROR);
        }
        // 保存用户信息
        userService.saveUserInfo(user);
    }

    @Override
    public void logout(String token) {
        if(StringUtils.hasLength(token)){
            String tokenKey = jwtUtils.getTokenKey(token);
            redisUtils.deleteObject(tokenKey);
        }
    }

    @Override
    public CaptchaDTO getCaptcha() {
        LineCaptcha lineCaptcha = CaptchaUtil.createLineCaptcha(200, 100);
        String captchaImageBase64Data = lineCaptcha.getImageBase64Data();
        String key = IdUtil.fastSimpleUUID();
        String captchaCode = lineCaptcha.getCode().toLowerCase();
        redisUtils.setCacheObject(Constants.CAPTCHA + key, captchaCode, 5, TimeUnit.MINUTES);
        return CaptchaDTO.builder()
                .captchaKey(key)
                .captchaBase64(captchaImageBase64Data).build();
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
