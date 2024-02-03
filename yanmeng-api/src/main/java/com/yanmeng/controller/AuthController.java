package com.yanmeng.controller;

import com.yanmeng.common.entity.Result;
import com.yanmeng.common.entity.Status;
import com.yanmeng.common.entity.dto.LoginDTO;
import com.yanmeng.generator.entity.bo.UserBO;
import com.yanmeng.service.AuthService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * DATETIME: 2023/11/28 14:29
 * USER: admin
 **/
@RequestMapping("/auth")
@RestController
@Tag(name = "认证接口")
public class AuthController {
    @Value("${safety.toke.name}")
    private String tokenName;
    @Value("${safety.toke.prefix}")
    private String tokenPrefix;
    @Qualifier("AuthServiceImpl")
    private final AuthService authService;
    private final HttpServletResponse response;
    private final HttpServletRequest request;

    @PostMapping("/login")
    public Result<String> login(@RequestBody LoginDTO login){
        String token = authService.login(login);
        response.addHeader(tokenName, tokenPrefix + " " + token);
        return Result.ok(Status.LOGINSUCCESS.getMsg(), token);
    }

    @PostMapping("/register")
    public Result<String> register(@RequestBody UserBO register){
        authService.register(register);
        return Result.ok(Status.REGISTERSUCCESS.getMsg());
    }

    @PostMapping("/logout")
    public Result<String> logout(){
        String token = request.getHeader(tokenName);
        String str = token.replace(tokenPrefix + " ", "");
        authService.logout(str);
        return Result.ok(Status.LOGOUTSUCCESS.getMsg());
    }

    @Autowired
    public AuthController(AuthService authService, HttpServletResponse response, HttpServletRequest request) {
        this.authService = authService;
        this.response = response;
        this.request = request;
    }
}
