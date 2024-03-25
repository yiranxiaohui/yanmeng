package com.yanmeng.controller;

import com.yanmeng.common.domain.Claims;
import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.AuthInfo;
import com.yanmeng.common.domain.dto.CaptchaDTO;
import com.yanmeng.common.domain.dto.LoginRequestDTO;
import com.yanmeng.common.domain.dto.LoginResponseDTO;
import com.yanmeng.framework.service.AuthService;
import com.yanmeng.generator.domain.entity.TUser;
import com.yanmeng.security.domain.model.LoginUser;
import com.yanmeng.security.utils.JwtUtils;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

/**
 * DATETIME: 2023/11/28 14:29
 * USER: admin
 **/
@RequestMapping("/auth")
@RestController
@RequiredArgsConstructor
@Tag(name = "认证接口")
public class AuthController {

    private final AuthService authService;
    private final JwtUtils jwtUtils;
    private final HttpServletRequest request;

    @GetMapping("/info")
    public Result<AuthInfo> getAuthInfo(){
        Claims claims = (Claims) request.getAttribute("claims");
        AuthInfo authInfo = authService.getAuthInfoByClaims(claims);
        return Result.ok(Status.SUCCESS, authInfo);
    }

    @PostMapping("/login")
    public Result<LoginResponseDTO> login(@RequestBody LoginRequestDTO login){
        LoginResponseDTO loginDTO = authService.login(login);
        return Result.ok(Status.LOGINSUCCESS.getMsg(), loginDTO);
    }

    @PostMapping("/register")
    public Result<String> register(@RequestBody TUser register){
        authService.register(register);
        return Result.ok(Status.REGISTERSUCCESS.getMsg());
    }

    @DeleteMapping("/logout")
    public Result<String> logout(){
//        LoginUser loginUser = jwtUtils.getClaims(request);
//        if(!ObjectUtils.isEmpty(loginUser)){
//            authService.logout(loginUser.getToken());
//        }
        return Result.ok(Status.LOGOUTSUCCESS.getMsg());
    }

    @GetMapping("/captcha")
    public Result<CaptchaDTO> getCaptcha(){
        CaptchaDTO captcha = authService.getCaptcha();
        return Result.ok(Status.SUCCESS, captcha);
    }
}
