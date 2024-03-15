package com.yanmeng.security.filter;

import com.yanmeng.security.domain.model.LoginUser;
import com.yanmeng.security.utils.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * DATETIME: 2024/2/2 23:16
 * USER: admin
 **/
@Component
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtUtils jwtUtils;

    public JwtAuthenticationFilter(JwtUtils jwtUtils) {
        this.jwtUtils = jwtUtils;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws IOException, ServletException {
        LoginUser loginUser = jwtUtils.getLoginUser(request);
        if(!ObjectUtils.isEmpty(loginUser)){
            jwtUtils.verityToken(loginUser);
            request.setAttribute("userId", loginUser.getUserId());
            request.setAttribute("loginUser", loginUser);
            SecurityContext context = SecurityContextHolder.getContext();
            UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(loginUser, null, loginUser.getAuthorities());
            context.setAuthentication(auth);
        }
        chain.doFilter(request, response);
    }
}
