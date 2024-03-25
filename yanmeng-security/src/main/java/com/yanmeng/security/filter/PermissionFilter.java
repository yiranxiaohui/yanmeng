package com.yanmeng.security.filter;

import com.yanmeng.common.domain.Claims;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jetbrains.annotations.NotNull;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class PermissionFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull FilterChain filterChain) throws ServletException, IOException {
        Claims claims = (Claims) request.getAttribute("claims");
        if(!ObjectUtils.isEmpty(claims) && !claims.getPermissions().contains(request.getRequestURI())){
            throw new AccessDeniedException("Access Denied due to insufficient permissions");
        }
        filterChain.doFilter(request, response);
    }
}
