package com.yiran.yanmeng.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yiran.yanmeng.entity.TUser;
import com.yiran.yanmeng.exception.GlobalException;
import com.yiran.yanmeng.exception.UserNotFoundException;
import com.yiran.yanmeng.response.Result;
import com.yiran.yanmeng.response.Status;
import com.yiran.yanmeng.service.TUserService;
import com.yiran.yanmeng.service.impl.TUserServiceImpl;
import com.yiran.yanmeng.utils.PasswordUtils;
import com.yiran.yanmeng.utils.SnowflakeUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * DATETIME: 2023/11/28 14:29
 * USER: admin
 **/
@RequestMapping("/auth")
@RestController
public class AuthController {
    @Value("${safety.toke.name}")
    private String tokenName;
    @Value("${safety.toke.prefix}")
    private String tokenPrefix;
    private final StringRedisTemplate redisTemplate;
    private final TUserService tUserService;
    private final SnowflakeUtils snowflakeUtils;

    @PostMapping("/login")
    public Result<String> login(@RequestBody Map<String, String> login, HttpServletResponse response){
        String username = login.get("username");
        String password = login.get("password");
        TUser user = tUserService.getOne(new QueryWrapper<TUser>().eq("username", username));
        if(null != user){
            boolean check = PasswordUtils.check(password, user.getPassword());
            if(!check) throw new GlobalException(Status.PASSWORDERROR);
            String token = UUID.randomUUID().toString().replace("-", "");
            redisTemplate.opsForValue().set(token, String.valueOf(user.getUserId()), 24, TimeUnit.HOURS);
            response.addHeader(tokenName, tokenPrefix + " " + token);
            return Result.ok(Status.LOGINSUCCESS.getMsg(), token);
        }else throw new UserNotFoundException();
    }

    @PostMapping("/register")
    public Result<String> register(@RequestBody TUser tUser){
        long id = snowflakeUtils.nextId();
        try {
            tUser.setUserId(id);
            tUser.setPassword(PasswordUtils.encrypt(tUser.getPassword()));
            tUser.setSalt(PasswordUtils.getSalt(tUser.getPassword()));
            tUser.setCreateTime(LocalDateTime.now());
            boolean save = tUserService.save(tUser);
            if(!save) throw new GlobalException(Status.USERALREADYFOUND);
        }catch (Exception e){
            throw new GlobalException(Status.USERPARAMERROR);
        }
        return Result.ok(Status.REGISTERSUCCESS.getMsg());
    }

    @PostMapping("/logout")
    public Result<String> logout(HttpServletRequest request){
        String token = request.getHeader(tokenName);
        String str = token.replace(tokenPrefix + " ", "");
        if(Boolean.TRUE.equals(redisTemplate.hasKey(str))){
            Boolean delete = redisTemplate.delete(str);
            if(Boolean.FALSE.equals(delete)) throw new GlobalException(Status.LOGOUTERROR);
        }
        return Result.ok(Status.LOGOUTSUCCESS.getMsg());
    }

    @Autowired
    public AuthController(StringRedisTemplate redisTemplate, TUserService tUserService, SnowflakeUtils snowflakeUtils) {
        this.redisTemplate = redisTemplate;
        this.tUserService = tUserService;
        this.snowflakeUtils = snowflakeUtils;
    }
}
