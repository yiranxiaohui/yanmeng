package com.yanmeng.security.filter;

import com.alibaba.fastjson2.JSON;
import com.yanmeng.common.domain.Claims;
import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.security.domain.model.LoginUser;
import com.yanmeng.security.utils.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.FilterChainProxy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * DATETIME: 2024/2/2 23:16
 * USER: admin
 **/
@Component
@Slf4j
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtUtils jwtUtils;

    @Override
    protected void doFilterInternal(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull FilterChain chain) throws IOException, ServletException {
        Claims claims = jwtUtils.getClaims(request);
        if(!ObjectUtils.isEmpty(claims)){
            jwtUtils.verityToken(claims);
            request.setAttribute("userId", claims.getUserId());
            request.setAttribute("claims", claims);
            SecurityContext context = SecurityContextHolder.getContext();
            List<SimpleGrantedAuthority> authorities = new ArrayList<>();
            claims.getRoles().forEach(i -> {
                authorities.add(new SimpleGrantedAuthority(i));
            });
            UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(claims, null, authorities);
            context.setAuthentication(auth);
        }
        chain.doFilter(request, response);
    }
}
