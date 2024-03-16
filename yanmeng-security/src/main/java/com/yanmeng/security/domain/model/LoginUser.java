package com.yanmeng.security.domain.model;

import com.alibaba.fastjson2.annotation.JSONField;
import com.yanmeng.generator.domain.entity.TUser;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.connection.ConnectionUtils;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.io.Serial;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * DATETIME: 2024/2/7 13:46
 * USER: admin
 **/
@Data
@Slf4j
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class LoginUser implements UserDetails {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户唯一标识
     */
    private String token;

    /**
     * 用户登录时间
     */
    private Long loginTime;

    /**
     * 过期时间
     */
    private Long expireTime;

    /**
     * 登录IP地址
     */
    private String ipAddr;

    /**
     * 登录地点
     */
    private String loginLocation;

    /**
     * 权限列表
     */
    private Set<String> permissions;

    /**
     * 认证列表
     */
    private List<SimpleGrantedAuthority> authorities;

    /**
     * 用户信息
     */
    private TUser tUser;

    public LoginUser(Long userId, Set<String> permissions, Set<String> roles, TUser tUser) {
        authorities = new ArrayList<>();
        roles.forEach(i -> authorities.add(new SimpleGrantedAuthority(i)));
        this.userId = userId;
        this.ipAddr = ipAddr;
        this.loginLocation = loginLocation;
        this.permissions = permissions;
        this.tUser = tUser;
    }

    public LoginUser(Long userId, String ipAddr, Set<String> permissions, Set<String> roles, TUser tUser) {
        authorities = new ArrayList<>();
        roles.forEach(i -> authorities.add(new SimpleGrantedAuthority(i)));
        this.userId = userId;
        this.ipAddr = ipAddr;
        this.loginLocation = loginLocation;
        this.permissions = permissions;
        this.tUser = tUser;
    }

    public Set<String> getRole(){
        if(CollectionUtils.isEmpty(authorities)) return null;
        return authorities.stream().map(SimpleGrantedAuthority::getAuthority).collect(Collectors.toSet());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @JSONField(serialize = false)
    @Override
    public String getPassword() {
        return this.tUser.getPassword();
    }

    @Override
    public String getUsername() {
        if(ObjectUtils.isEmpty(tUser)) return null;
        return tUser.getUsername();
    }

    /**
     * 账号是否未过期，过期无法验证
     * @return true
     */
    @JSONField(serialize = false)
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /**
     * 指定用户是否解锁，锁定的用户无法进行身份验证
     * @return true
     */
    @JSONField(serialize = false)
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    /**
     * 指示是否过期的用户的凭据（密码），过期的凭证防止认证
     * @return true
     */
    @JSONField(serialize = false)
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * 是否可用，禁用的用户不能身份验证
     * @return true
     */
    @JSONField(serialize = false)
    @Override
    public boolean isEnabled() {
        return true;
    }
}
