package com.yanmeng;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * DATETIME: 2024/2/2 20:21
 * USER: admin
 **/
@SpringBootTest
@Slf4j
public class EncodeTest {
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Test
    public void test01(){
        String encode = bCryptPasswordEncoder.encode("123456");
        log.info(encode);
    }

    @Autowired
    public EncodeTest(BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }
}
