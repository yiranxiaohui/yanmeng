package com.yanmeng;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication()
@MapperScan("com.yanmeng.common.base.mapper")
//@MapperScan("com.yanmeng.common.mapstruct.mapper")
@EnableMethodSecurity(securedEnabled = true, jsr250Enabled = true)
@EnableTransactionManagement

public class YanmengApplication {

    public static void main(String[] args) {
        SpringApplication.run(YanmengApplication.class, args);
    }

}
