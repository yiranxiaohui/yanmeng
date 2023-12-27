package com.yanmeng;

import com.yanmeng.common.utils.SnowflakeUtils;
import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;

/**
 * DATETIME: 2023/12/2 12:08
 * USER: admin
 **/
@SpringBootTest
public class SnowflakeTest {

    @Autowired
    private SnowflakeUtils snowflakeUtils;

    @Test
    public void testGetTime() {
        Date date = new Date();
        System.out.println("date = " + date.getTime());
    }

    @Test
    public void testSnowflakeUtils(){
        for (int i = 0; i < 10; i++) {
            System.out.println("snowflakeUtils = " + snowflakeUtils.nextId());
        }
    }
}
