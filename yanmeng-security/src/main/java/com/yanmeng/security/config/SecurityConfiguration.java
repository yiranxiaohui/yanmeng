package com.yanmeng.security.config;

import com.yanmeng.security.auth.LoginFailureHandler;
import com.yanmeng.security.auth.LoginSuccessHandler;
import com.yanmeng.security.auth.MyAuthenticationEntryPoint;
import com.yanmeng.security.filter.JwtAuthenticationFilter;
import com.yanmeng.security.service.impl.AuthenticationManagerImpl;
import com.yanmeng.security.service.impl.UserDetailsServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

/**
 * DATETIME: 2024/2/2 11:24
 * USER: admin
 **/
@Configuration
@EnableWebSecurity
public class SecurityConfiguration {
    private final UserDetailsServiceImpl userDetailsService;
    private final LoginSuccessHandler loginSuccessHandler;
    private final LoginFailureHandler loginFailureHandler;
    private final MyAuthenticationEntryPoint myAuthenticationEntryPoint;
    private final AuthenticationManagerImpl authenticationManager;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> {
                    auth.requestMatchers("/auth/**").permitAll()
                            .requestMatchers("/chat/sse").permitAll()
                            .requestMatchers("/swagger-resources/**", "/webjars/**", "/api-docs/**","/v3/**","/swagger-ui.html/**").permitAll()
                            .requestMatchers("/error").permitAll()
                            .anyRequest()
                            .authenticated();
                }
        );
        http.userDetailsService(userDetailsService);
        http.csrf(AbstractHttpConfigurer::disable);
        http.cors(AbstractHttpConfigurer::disable);
        http.exceptionHandling(e -> {
            e.authenticationEntryPoint(myAuthenticationEntryPoint);
            // 无权限访问
//            e.accessDeniedHandler();
        });
//        http.formLogin(login -> {
//            login.loginProcessingUrl("/auth/login").permitAll();
//        });
        http.addFilter(jwtAuthenticationFilter);
        http.authenticationManager(authenticationManager);
        return http.build();
    }

    @Autowired
    public SecurityConfiguration(UserDetailsServiceImpl userDetailsService, LoginSuccessHandler loginSuccessHandler, LoginFailureHandler loginFailureHandler, MyAuthenticationEntryPoint myAuthenticationEntryPoint, AuthenticationManagerImpl authenticationManager, JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.userDetailsService = userDetailsService;
        this.loginSuccessHandler = loginSuccessHandler;
        this.loginFailureHandler = loginFailureHandler;
        this.myAuthenticationEntryPoint = myAuthenticationEntryPoint;
        this.authenticationManager = authenticationManager;
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

}
