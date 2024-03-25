package com.yanmeng;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.web.FilterChainProxy;

@SpringBootTest
public class FilterTest {

    @Autowired
    private FilterChainProxy filterChainProxy;

    @Test
    public void test01(){
        System.out.println("filterChainProxy = " + filterChainProxy);
    }
}
