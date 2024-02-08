package com.yanmeng.framework.service.impl;

import org.springframework.security.core.GrantedAuthority;

/**
 * DATETIME: 2024/2/2 12:27
 * USER: admin
 **/
public class GrantedAuthorityImpl implements GrantedAuthority {
    private final String role;

    public GrantedAuthorityImpl(String role) {
        this.role = role;
    }

    @Override
    public String getAuthority() {
        return role;
    }
}
