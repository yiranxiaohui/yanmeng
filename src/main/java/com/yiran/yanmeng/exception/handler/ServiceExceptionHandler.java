package com.yiran.yanmeng.exception.handler;

import com.yiran.yanmeng.exception.GlobalException;
import com.yiran.yanmeng.exception.TokenNotFoundException;
import com.yiran.yanmeng.exception.UserNotFoundException;
import com.yiran.yanmeng.response.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * DATETIME: 2023/12/1 21:10
 * USER: admin
 **/
@RestControllerAdvice
public class ServiceExceptionHandler {

    /**
     * 用户不存在的异常处理
     * @param exception
     * @return
     */
    @ExceptionHandler(UserNotFoundException.class)
    public Result<String> userNotFound(UserNotFoundException exception){
        return Result.fail(exception.getCode(), exception.getMessage());
    }

    @ExceptionHandler(TokenNotFoundException.class)
    public Result<String> jwtNotFound(TokenNotFoundException exception){
        return Result.fail(exception.getCode(), exception.getMessage());
    }

    @ExceptionHandler(GlobalException.class)
    public Result<String> globalException(GlobalException exception) {
        return Result.fail(exception.getCode(), exception.getMessage());
    }
}
