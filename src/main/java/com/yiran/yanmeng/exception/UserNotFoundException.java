package com.yiran.yanmeng.exception;

import com.yiran.yanmeng.response.Status;

/**
 * DATETIME: 2023/12/1 21:07
 * USER: admin
 **/
public class UserNotFoundException extends RuntimeException{
    private final Integer code;

    public UserNotFoundException() {
        super(Status.USERNOTFOUND.getMsg());
        this.code = Status.USERINFOSEARCHSUCCESS.getCode();
    }

    public Integer getCode() {
        return code;
    }
}
