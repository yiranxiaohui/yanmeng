package com.yanmeng.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * DATETIME: 2024/2/3 10:01
 * USER: admin
 **/
@Configuration
public class SecurityBeanConfiguration {

//    @Bean
//    public AuthenticationManager authenticationManager(){
//        return authentication -> authentication;
//    }

    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
