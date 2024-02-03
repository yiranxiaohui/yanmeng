package com.yanmeng.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.entity.Status;
import com.yanmeng.common.entity.dto.LoginDTO;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.PasswordUtils;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.generator.base.service.UserBaseService;
import com.yanmeng.generator.entity.bo.UserBO;
import com.yanmeng.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * DATETIME: 2023/12/23 16:39
 * USER: admin
 **/
@Service
public class AuthServiceImpl implements AuthService {
    private final UserBaseService userService;
    private final StringRedisTemplate redisTemplate;
    private final SnowflakeUtils snowflakeUtils;
    private final HttpServletRequest request;

    @Override
    public String login(LoginDTO login) {
        if(null == login.getUsername() && null == login.getPassword()) throw new GlobalException(Status.USERPARAMERROR);
        // 获取数据库中的用户数据
        UserBO user = userService.getOne(new QueryWrapper().eq("username", login.getUsername()));
        if(null == user) throw new GlobalException(Status.USERNOTFOUND);
        // 对密码进行校验
        boolean check = PasswordUtils.check(login.getPassword(), user.getPassword());
        if(!check) throw new GlobalException(Status.PASSWORDERROR);
        // 利用UUID生成Token
        String token = UUID.randomUUID().toString().replace("-", "");
        // 把Token存进Redis中，有效期为24小时
        redisTemplate.opsForValue().set(token, String.valueOf(user.getUserId()), 24, TimeUnit.HOURS);
        // 刷新用户最后登录时间
        user.setLastLoginTime(LocalDateTime.now());
        // 刷新用户最后登录IP
        user.setLastLoginIp(request.getLocalAddr());
        userService.updateById(user);
        SecurityContext context = SecurityContextHolder.getContext();
        UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(user.getUsername(), null, null);
        context.setAuthentication(auth);
        return token;
    }

    @Override
    public void register(UserBO user) {
        if(null == user.getUsername() && null == user.getPassword()) throw new GlobalException(Status.USERPARAMERROR);
        UserBO temp = userService.getOne(new QueryWrapper().eq("username", user.getUsername()));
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
    public AuthServiceImpl(UserBaseService userService, StringRedisTemplate redisTemplate, SnowflakeUtils snowflakeUtils, HttpServletRequest request) {
        this.userService = userService;
        this.redisTemplate = redisTemplate;
        this.snowflakeUtils = snowflakeUtils;
        this.request = request;
    }
}
