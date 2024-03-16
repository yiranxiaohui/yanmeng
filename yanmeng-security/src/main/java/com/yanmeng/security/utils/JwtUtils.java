package com.yanmeng.security.utils;

import cn.hutool.core.util.IdUtil;
import cn.hutool.jwt.Claims;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTCreator;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.yanmeng.common.constant.Constants;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.utils.RedisUtils;
import com.yanmeng.security.domain.model.LoginUser;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import javax.crypto.SecretKey;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * DATETIME: 2024/2/7 13:41
 * USER: admin
 **/
@Component
@Slf4j
@Data
public class JwtUtils {
    /**
     * 令牌自定义标识
     */
    @Value("${safety.token.header}")
    private String header;

    /**
     * 令牌前缀
     */
    @Value("${safety.token.prefix}")
    private String prefix;

    // 令牌秘钥
    @Value("${safety.token.secret}")
    private String secret;

    // 令牌有效期（默认30分钟）
    @Value("${safety.token.expireTime}")
    private int expireTime;

    @Value("${safety.token.expireTimeWeb}")
    private Integer expireTimeWeb;

    private static final long MILLIS_SECOND = 1000;

    private static final long MILLIS_MINUTE = 60 * MILLIS_SECOND;

    private static final Long MILLIS_MINUTE_TEN = 20 * 60 * 1000L;

    private final RedisUtils redisUtils;

    public LoginUser getLoginUser(HttpServletRequest request){
        String token = getToken(request);
        if(StringUtils.hasText(token)){
            try{
                Map<String, Claim> map = parseToken(token);
                Claim claim = map.get(Constants.LOGIN_USER_KEY);
                String uuid = (String) JSON.parse(claim.asString());
                String userKey = getTokenKey(uuid);
                LoginUser loginUser = (LoginUser) redisUtils.getCacheObject(userKey);
                return loginUser;
            } catch (Exception e){
                log.error("解析Token出现错误！");
            }

        }
        return null;
    }

    public String getToken(HttpServletRequest request){
        String token = request.getHeader(header);
        if(StringUtils.hasText(token) && token.startsWith(prefix)){
            token = token.replace(prefix+" ", "");
        }
        return token;
    }

    public String createToken(LoginUser loginUser){
        String token = IdUtil.fastUUID();
        loginUser.setToken(token);
        setLoginUserInfo(loginUser);
        refreshToken(loginUser);
        Map<String, Object> claims = new HashMap<>();
        claims.put(Constants.LOGIN_USER_KEY, token);
        return createToken(claims);
    }

    public String addJwtToHeader(LoginUser loginUser, HttpServletResponse response){
        String token = createToken(loginUser);
        if(!StringUtils.hasLength(token)) throw new GlobalException(Status.TOKENBUILDERROR);
        token = prefix + " " + token;
        response.addHeader(header, token);
        return token;
    }


    public void verityToken(LoginUser loginUser){
        long expireTime = loginUser!=null ? loginUser.getExpireTime() : 0;
        long currentTime = System.currentTimeMillis();
        if(expireTime - currentTime <= MILLIS_MINUTE_TEN){
            log.info("刷新token");
            refreshToken(loginUser);
        }
    }

    public void refreshToken(LoginUser loginUser){
        long loginTime = System.currentTimeMillis();
        loginUser.setLoginTime(loginTime);
        loginUser.setExpireTime(loginTime + expireTime * MILLIS_MINUTE);
        String userKey = getTokenKey(loginUser.getToken());
        redisUtils.setCacheObject(userKey, loginUser, expireTime, TimeUnit.MINUTES);
    }

    /**
     * 设置登录用户信息
     * @param loginUser 登录用户
     */
    public void setLoginUserInfo(LoginUser loginUser){


    }

    private Map<String, Claim> parseToken(String token){
        Algorithm algorithm = Algorithm.HMAC512(secret);
        DecodedJWT jwt = JWT
                .require(algorithm)
                .build()
                .verify(token);
        return jwt.getClaims();
    }


    /**
     * 从数据声明生成令牌
     * @param claims
     * @return
     */
    public String createToken(Map<String, Object> claims) {
        Algorithm algorithm = Algorithm.HMAC512(secret);
        JWTCreator.Builder builder = JWT.create();
        Set<String> keySet = claims.keySet();
        keySet.stream().iterator().forEachRemaining(i -> {
            builder.withClaim(i, JSON.toJSONString(claims.get(i)));
        });
        return builder.sign(algorithm);
    }


    public String getTokenKey(String uuid){
        return Constants.LOGIN_TOKEN_KEY + uuid;
    }

    @Autowired
    public JwtUtils(RedisUtils redisUtils) {
        this.redisUtils = redisUtils;
    }
}
