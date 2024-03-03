package com.yanmeng.security.entity;

import com.alibaba.fastjson2.JSON;
import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * DATETIME: 2024/2/3 11:20
 * USER: admin
 **/
public class Response {
    public static void back(HttpServletResponse response, Status status){
        try{
            response.setContentType("application/json;charset=utf-8");
            PrintWriter writer = response.getWriter();
            writer.write(JSON.toJSONString(Result.ok(status)));
            writer.flush();
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
