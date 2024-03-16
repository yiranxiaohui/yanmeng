package com.yanmeng.framework.service.impl;

import com.alibaba.fastjson2.JSON;
import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.LoginDTO;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.PasswordUtils;
import com.yanmeng.common.utils.RedisUtils;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.service.AuthService;
import com.yanmeng.generator.base.service.UserBaseService;
import com.yanmeng.generator.domain.entity.TUser;
import com.yanmeng.security.domain.model.LoginUser;
import com.yanmeng.security.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;

/**
 * DATETIME: 2023/12/23 16:39
 * USER: admin
 **/
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserBaseService userService;
    private final SnowflakeUtils snowflakeUtils;
    private final HttpServletRequest request;
    private final HttpServletResponse response;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;
    private final RedisUtils redisUtils;

    @Override
    public LoginDTO login(LoginDTO login) {
        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(login.getUsername(), login.getPassword()));
        } catch (Exception e){
            throw new GlobalException(Status.LOGINERROR);
        }
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        if(ObjectUtils.isEmpty(loginUser)) return null;
        loginUser.setIpAddr(request.getLocalAddr());
        String token = jwtUtils.addJwtToHeader(loginUser, response);
        loginUser.setToken(token);
        return JSON.parseObject(JSON.toJSONString(loginUser), LoginDTO.class);
    }

    @Override
    public void register(TUser user) {
        if(null == user.getUsername() && null == user.getPassword()) throw new GlobalException(Status.USERPARAMERROR);
        TUser temp = userService.getOne(new QueryWrapper().eq("username", user.getUsername()));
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
            boolean save = userService.save(user);
            // 检查数据库是否保存成功
            if(!save) throw new GlobalException(Status.USERALREADYFOUND);
        }catch (Exception e){
            throw new GlobalException(Status.USERPARAMERROR);
        }
    }

    @Override
    public void logout(String token) {
        if(StringUtils.hasLength(token)){
            String tokenKey = jwtUtils.getTokenKey(token);
            redisUtils.deleteObject(tokenKey);
        }
    }
}
