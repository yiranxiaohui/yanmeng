package com.yiran.yanmeng.exception;

import com.yiran.yanmeng.response.Status;

/**
 * DATETIME: 2023/12/2 12:32
 * USER: admin
 **/
public class GlobalException  extends RuntimeException{

    private final Integer code;
    public GlobalException(Status status) {
        super(status.getMsg());
        this.code = status.getCode();
    }

    public Integer getCode() {
        return code;
    }
}
