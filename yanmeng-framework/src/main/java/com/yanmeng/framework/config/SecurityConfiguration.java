package com.yanmeng.framework.config;

import com.yanmeng.framework.service.impl.UserDetailsServiceImpl;
import com.yanmeng.security.auth.MyAccessDeniedHandler;
import com.yanmeng.security.auth.MyAuthenticationEntryPoint;
import com.yanmeng.security.config.IgnoreUrlsConfiguration;
import com.yanmeng.security.filter.JwtAuthenticationFilter;
import com.yanmeng.security.filter.PermissionFilter;
import com.yanmeng.security.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.util.List;

/**
 * DATETIME: 2024/2/2 11:24
 * USER: admin
 **/
@Configuration
@RequiredArgsConstructor
@EnableWebSecurity

public class SecurityConfiguration {
    private final UserDetailsServiceImpl userDetailsService;
    private final MyAuthenticationEntryPoint myAuthenticationEntryPoint;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final IgnoreUrlsConfiguration ignoreUrlsConfiguration;
    private final MyAccessDeniedHandler myAccessDeniedHandler;
    private final PermissionFilter permissionFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        List<String> ignoreUrls = ignoreUrlsConfiguration.getIgnoreUrls();
        http.authorizeHttpRequests(auth -> {
            for(String url : ignoreUrls){
                auth.requestMatchers(url).permitAll();
            }
            // 对于其他路径，则需要进行认证
            auth.anyRequest().authenticated();
        });
        http.userDetailsService(userDetailsService);
        // 因为不需要session，所以关闭csrf
        http.csrf(AbstractHttpConfigurer::disable);
        http.cors(Customizer.withDefaults());
        http.exceptionHandling(e -> {
            e.authenticationEntryPoint(myAuthenticationEntryPoint);
            e.accessDeniedHandler(myAccessDeniedHandler);
        });
//        http.sessionManagement(s -> {
//            s.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
//        });
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        http.addFilterBefore(permissionFilter, AuthorizationFilter.class);
//        http.authenticationManager(authenticationManager);
        return http.build();
    }

}
