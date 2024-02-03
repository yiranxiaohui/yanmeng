//package com.yanmeng.interceptor;
//
//import com.yanmeng.common.entity.Status;
//import com.yanmeng.common.exception.GlobalException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.data.redis.core.StringRedisTemplate;
//import org.springframework.stereotype.Component;
//import org.springframework.stereotype.Service;
//import org.springframework.util.StringUtils;
//import org.springframework.web.servlet.HandlerInterceptor;
//
///**
// * DATETIME: 2023/12/1 22:43
// * USER: admin
// **/
//@Component
//@Slf4j
//public class TokenInterceptor implements HandlerInterceptor {
//    @Value("${safety.toke.name}")
//    private String jwtName;
//    @Value("${safety.toke.prefix}")
//    private String jwtPrefix;
//    private final StringRedisTemplate redisTemplate;
//
//    @Override
//    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
//        if("OPTIONS".equals(request.getMethod())) return true;
//        String str = request.getHeader(jwtName);
////        log.info(str);
//        if(StringUtils.hasLength(str)){
//            String token = str.replaceFirst(jwtPrefix + " ", "");
//            String userId = redisTemplate.opsForValue().get(token);
//            if(null == userId) throw new GlobalException(Status.TOKENEXCEPTION);
//            request.setAttribute("userId", Long.parseLong(userId));
//        }else throw new GlobalException(Status.TOKENEXCEPTION);
//        return true;
//    }
//
//    @Autowired
//    public TokenInterceptor(StringRedisTemplate redisTemplate) {
//        this.redisTemplate = redisTemplate;
//    }
//}
