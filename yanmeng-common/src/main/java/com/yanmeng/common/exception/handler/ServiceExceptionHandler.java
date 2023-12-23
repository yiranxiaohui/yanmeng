package com.yanmeng.common.exception.handler;

import com.yanmeng.common.entity.Result;
import com.yanmeng.common.exception.GlobalException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * DATETIME: 2023/12/1 21:10
 * USER: admin
 **/
@RestControllerAdvice
@Slf4j
public class ServiceExceptionHandler {
    @ExceptionHandler(GlobalException.class)
    public Result<String> globalException(GlobalException exception) {
        log.error("返回"+exception.getMessage()+"："+exception.getMessage());
        return Result.fail(exception.getCode(), exception.getMessage());
    }
}
