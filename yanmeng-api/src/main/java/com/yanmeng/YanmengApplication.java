package com.yanmeng;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication()
@MapperScan("com.yanmeng.generator.mapper")
@EnableMethodSecurity(securedEnabled = true, jsr250Enabled = true)
public class YanmengApplication {

    public static void main(String[] args) {
        SpringApplication.run(YanmengApplication.class, args);
    }

}
