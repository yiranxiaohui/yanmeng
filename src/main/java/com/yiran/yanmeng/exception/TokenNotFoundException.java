package com.yiran.yanmeng.exception;

import com.yiran.yanmeng.response.Status;

/**
 * DATETIME: 2023/12/1 23:03
 * USER: admin
 **/
public class TokenNotFoundException extends RuntimeException{
    private Integer code;
    public TokenNotFoundException() {
        super(Status.TOKENEXCEPTION.getMsg());
        this.code = Status.TOKENEXCEPTION.getCode();
    }

    public Integer getCode() {
        return code;
    }
}
