package com.yanmeng.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.entity.Status;
import com.yanmeng.common.entity.dto.Login;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.PasswordUtils;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.framework.service.AuthService;
import com.yanmeng.generator.base.service.UserBaseService;
import com.yanmeng.generator.domain.entity.TUser;
import com.yanmeng.security.domain.model.LoginUser;
import com.yanmeng.security.utils.JwtUtils;
import com.yanmeng.framework.service.PermService;
import com.yanmeng.framework.service.RoleService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * DATETIME: 2023/12/23 16:39
 * USER: admin
 **/
@Service
public class AuthServiceImpl implements AuthService {
    private final UserBaseService userService;
    private final PermService permService;
    private final RoleService roleService;
    private final StringRedisTemplate redisTemplate;
    private final SnowflakeUtils snowflakeUtils;
    private final HttpServletRequest request;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;

    @Override
    public String login(Login login) {
        Authentication authentication = null;

        try {
            authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(login.getUsername(), login.getPassword()));
        } catch (Exception e){
            throw new GlobalException(Status.LOGINERROR);
        }

        LoginUser loginUser = (LoginUser) authentication.getPrincipal();

        return jwtUtils.createToken(loginUser);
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
        if(Boolean.TRUE.equals(redisTemplate.hasKey(token))){
            Boolean delete = redisTemplate.delete(token);
            if(Boolean.FALSE.equals(delete)) throw new GlobalException(Status.LOGOUTERROR);
        }
    }

    @Autowired
    public AuthServiceImpl(UserBaseService userService, PermService permService, RoleService roleService, StringRedisTemplate redisTemplate, SnowflakeUtils snowflakeUtils, HttpServletRequest request, JwtUtils jwtUtils, AuthenticationManager authenticationManager) {
        this.userService = userService;
        this.permService = permService;
        this.roleService = roleService;
        this.redisTemplate = redisTemplate;
        this.snowflakeUtils = snowflakeUtils;
        this.request = request;
        this.jwtUtils = jwtUtils;
        this.authenticationManager = authenticationManager;
    }
}
