package com.yanmeng;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTCreator;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.yanmeng.security.domain.model.LoginUser;
import org.junit.jupiter.api.Test;
import org.springframework.beans.BeanUtils;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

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

//    @Test
//    public void test02(){
//        Map<String, Object> claims = new HashMap<>();
//        UserToken userToken = UserToken.builder().userId(1L).expiresAt(1L).build();
//        String jsonString = JSON.toJSONString(userToken);
//        Map map = JSON.parseObject(jsonString, Map.class);
//        System.out.println("map = " + map);
//    }
//
//    @Test
//    public void test03(){
//        Map<String, Object> claims = new HashMap<>();
//        UserToken userToken = UserToken.builder().userId(1L).expiresAt(1L).build();
//        BeanUtils.copyProperties(userToken, claims);
//        System.out.println("claims = " + claims);
//    }
//
//    private String secret = "1234567890";
//    @Test
//    public void test04(){
//        Algorithm algorithm = Algorithm.HMAC512(secret);
//        JWTCreator.Builder builder = JWT.create();
//        UserToken userToken = UserToken.builder().userId(1L).expiresAt(1L).build();
//        builder.withPayload(JSON.toJSONString(userToken));
//        String sign = builder.sign(algorithm);
//        DecodedJWT jwt = JWT
//                .require(algorithm)
//                .build()
//                .verify(sign);
//        String payload = jwt.getPayload();
//        System.out.println("payload = " + payload);
//        Map<String, Claim> claims = jwt.getClaims();
//        System.out.println("claims = " + claims);
//    }
//
//    @Test
//    public void test05(){
//        LoginUser loginUser = new LoginUser(1L, "localhost", Set.of("/ping", "/user"), Set.of("ADMIN"), null);
////        System.out.println("JSON.toJSONString(loginUser) = " + JSON.toJSONString(loginUser));
////        UserToken userToken = new UserToken();
////        BeanUtils.copyProperties(loginUser, userToken);
////        System.out.println("userToken = " + userToken);
//
////        UserToken userToken = JSON.copyTo(loginUser, UserToken.class);
////        UserToken userToken1 = JSON.copyTo(loginUser, UserToken.class);
////        System.out.println("userToken1 = " + userToken1)
////        System.out.println("userToken = " + userToken);
//        Object json = JSON.toJSON(loginUser);
//        System.out.println("json = " + json);
////        UserToken user = (UserToken) JSON.toJSON(loginUser);
////        System.out.println("user = " + user);
////        UserToken userToken = JSON.to(UserToken.class, loginUser);
////        System.out.println("userToken = " + userToken);
//        String jsonString = JSON.toJSONString(loginUser);
//        UserToken userToken = JSON.parseObject(jsonString, UserToken.class);
//        System.out.println("userToken = " + userToken);
//    }
}
