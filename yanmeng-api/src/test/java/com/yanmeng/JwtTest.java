package com.yanmeng;

import cn.hutool.core.util.IdUtil;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.crypto.SecretKey;
import java.util.HashMap;
import java.util.Map;

/**
 * DATETIME: 2024/2/7 23:24
 * USER: admin
 **/
@SpringBootTest
public class JwtTest {

    @Test
    public void test(){
//        String token = IdUtil.fastUUID();
//        Map<String, Object> claims = new HashMap<>();
//        claims.put("LOGIN_USER_KEY", token);
//        SecretKey build = Jwts.SIG.HS512.key().build();
//
//        String jwt = Jwts.builder().claims(claims).signWith(build).compact();
//        System.out.println("jwt = " + jwt);
    }
}
