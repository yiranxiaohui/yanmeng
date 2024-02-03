package com.yanmeng.security.filter;

import com.yanmeng.common.entity.Status;
import com.yanmeng.common.exception.GlobalException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.io.IOException;

/**
 * DATETIME: 2024/2/2 23:16
 * USER: admin
 **/
@Component
@Slf4j
public class JwtAuthenticationFilter extends BasicAuthenticationFilter {
    private final AuthenticationManager authenticationManager;
    @Value("${safety.toke.name}")
    private String jwtName;
    @Value("${safety.toke.prefix}")
    private String jwtPrefix;
    private final StringRedisTemplate redisTemplate;

    public JwtAuthenticationFilter(AuthenticationManager authenticationManager, StringRedisTemplate redisTemplate) {
        super(authenticationManager);
        this.authenticationManager = authenticationManager;
        this.redisTemplate = redisTemplate;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws IOException, ServletException {
        if("OPTIONS".equals(request.getMethod())){
            chain.doFilter(request, response);
        }
        String str = request.getHeader(jwtName);
        log.info(str);
        if(StringUtils.hasLength(str)){
            String token = str.replaceFirst(jwtPrefix + " ", "");
            String userId = redisTemplate.opsForValue().get(token);
            if(null == userId) throw new GlobalException(Status.TOKENEXCEPTION);
            request.setAttribute("userId", Long.parseLong(userId));
        }else throw new GlobalException(Status.TOKENEXCEPTION);
        SecurityContext context = SecurityContextHolder.getContext();
        UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken("123", null, null);
        context.setAuthentication(auth);
        chain.doFilter(request, response);
    }
}
