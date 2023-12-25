package com.yanmeng;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication()
//@MapperScan("com.yanmeng.common.mapper")
@MapperScan("com.yanmeng.common.mapper")
public class YanmengApplication {

    public static void main(String[] args) {
        SpringApplication.run(YanmengApplication.class, args);
    }

}
