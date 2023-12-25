package com.yanmeng.common.exception.handler;

import com.yanmeng.common.entity.Result;
import com.yanmeng.common.exception.GlobalException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * DATETIME: 2023/12/1 21:10
 * USER: admin
 **/
@RestControllerAdvice
@Slf4j
public class ServiceExceptionHandler {
    private final HttpServletRequest request;

    @ExceptionHandler(GlobalException.class)
    public Result<String> globalException(GlobalException exception) {
        log.error("对于来自"+request.getLocalAddr()+request.getRequestURI()+"的请求,返回"+exception.getCode()+",错误信息为："+exception.getMessage());
        return Result.fail(exception.getCode(), exception.getMessage());
    }

    @Autowired
    public ServiceExceptionHandler(HttpServletRequest request) {
        this.request = request;
    }
}
