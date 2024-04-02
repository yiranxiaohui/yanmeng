package com.yanmeng.security.filter;

import com.yanmeng.common.domain.Claims;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.exception.GlobalException;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Slf4j
public class PermissionFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull FilterChain filterChain) throws ServletException, IOException {
        Claims claims = (Claims) request.getAttribute("claims");
        if(!ObjectUtils.isEmpty(claims) && !claims.getPermissions().contains(request.getRequestURI())){
//            log.error(request.getRequestURI());
            log.error("对于来自"+request.getLocalAddr()+request.getRequestURI()+"的请求,返回" + Status.USERPERMDEFICIENCY.getCode()+",错误信息为：" + Status.USERPERMDEFICIENCY.getMsg());
//            throw new GlobalException(Status.USERPERMDEFICIENCY);
            throw new AccessDeniedException("Access Denied due to insufficient permissions");
        }
        filterChain.doFilter(request, response);
    }
}
