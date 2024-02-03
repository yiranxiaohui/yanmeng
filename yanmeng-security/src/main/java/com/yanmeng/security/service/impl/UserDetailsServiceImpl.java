package com.yanmeng.security.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.entity.Status;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.generator.base.service.impl.UserBaseServiceImpl;
import com.yanmeng.generator.entity.bo.UserBO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * DATETIME: 2024/2/2 12:14
 * USER: admin
 **/
@Service
@Slf4j
public class UserDetailsServiceImpl implements UserDetailsService {
    private final UserBaseServiceImpl userBaseService;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Object principal;
        if(null != authentication) {
            principal = authentication.getPrincipal();
        }
        UserBO user = userBaseService.getOne(new QueryWrapper().eq("username", username));
        if(null == user){
            log.error("{}用户不存在", username);
            throw new GlobalException(Status.USERNOTFOUND);
        }
        List<GrantedAuthorityImpl> list =  new ArrayList<>();
        list.add(new GrantedAuthorityImpl("user"));
        String encode = bCryptPasswordEncoder.encode("123456");
        UserDetails userDetails = new User(user.getUsername(), encode, list);
        return userDetails;
    }

    @Autowired
    public UserDetailsServiceImpl(UserBaseServiceImpl userBaseService, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userBaseService = userBaseService;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }
}
