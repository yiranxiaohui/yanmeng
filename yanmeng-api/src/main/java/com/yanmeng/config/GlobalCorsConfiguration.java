//package com.yanmeng.config;
//
////import com.yanmeng.interceptor.TokenInterceptor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.servlet.config.annotation.CorsRegistry;
//import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
///**
// * DATETIME: 2023/12/25 13:23
// * USER: admin
// **/
//@Configuration
//public class GlobalCorsConfiguration implements WebMvcConfigurer {
////    private final TokenInterceptor tokenInterceptor;
//
////    @Override
////    public void addInterceptors(InterceptorRegistry registry) {
////        registry.addInterceptor(tokenInterceptor)
////                .excludePathPatterns("/auth/**")
////                .excludePathPatterns("/chat/sse")
////                .excludePathPatterns("/swagger-resources/**", "/webjars/**", "/api-docs/**","/v3/**","/swagger-ui.html/**")
////                .excludePathPatterns("/error")
////                .excludePathPatterns("/ping")
////                .addPathPatterns("/**");
////    }
//    @Override
//    public void addCorsMappings(CorsRegistry registry) {
//        registry.addMapping("/**")
//                .allowedOrigins("*")
//                .allowedMethods("PUT", "GET", "POST", "DELETE", "PATCH", "OPTIONS")
//                .maxAge(3600);
//    }
//
////    @Autowired
////    public GlobalCorsConfiguration(TokenInterceptor tokenInterceptor) {
////        this.tokenInterceptor = tokenInterceptor;
////    }
//}
