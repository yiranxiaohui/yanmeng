package com.yanmeng.controller;

import com.yanmeng.common.entity.Result;
import com.yanmeng.common.entity.Status;
import com.yanmeng.common.entity.dto.Login;
import com.yanmeng.framework.service.AuthService;
import com.yanmeng.generator.domain.entity.TUser;
import com.yanmeng.security.domain.model.LoginUser;
import com.yanmeng.security.utils.JwtUtils;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * DATETIME: 2023/11/28 14:29
 * USER: admin
 **/
@RequestMapping("/auth")
@RestController
@Tag(name = "认证接口")
public class AuthController {
    @Value("${safety.token.header}")
    private String tokenName;
    @Value("${safety.token.prefix}")
    private String tokenPrefix;
    @Qualifier("AuthServiceImpl")
    private final AuthService authService;
    private final JwtUtils jwtUtils;
    private final HttpServletResponse response;
    private final HttpServletRequest request;

    @PostMapping("/login")
    public Result<String> login(@RequestBody Login login){
        String token = authService.login(login);
        response.addHeader(tokenName, tokenPrefix + " " + token);
        return Result.ok(Status.LOGINSUCCESS.getMsg(), token);
    }

    @PostMapping("/register")
    public Result<String> register(@RequestBody TUser register){
        authService.register(register);
        return Result.ok(Status.REGISTERSUCCESS.getMsg());
    }

    @PostMapping("/logout")
    public Result<String> logout(){
        LoginUser loginUser = jwtUtils.getLoginUser(request);
        if(!ObjectUtils.isEmpty(loginUser)){
            authService.logout(loginUser.getToken());
        }
        return Result.ok(Status.LOGOUTSUCCESS.getMsg());
    }

    @Autowired
    public AuthController(AuthService authService, JwtUtils jwtUtils, HttpServletResponse response, HttpServletRequest request) {
        this.authService = authService;
        this.jwtUtils = jwtUtils;
        this.response = response;
        this.request = request;
    }
}
