package com.yanmeng;

import lombok.Data;
import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootTest
public class PermTest {


    @Test
    public void test01(){
        String s = "/user/info";
        s = s.substring(1);
        s = s.substring(s.indexOf("/"));
        String[] split = s.split("/");
        Arrays.stream(split).forEach((i) -> {
            System.out.println("i = " + i);
        });

//        User user = new User();
//        List<String> name = user.getName();
//        name.add("xiaohui");
//        name.add("xiaoming");
//        System.out.println("user = " + user.getName());

    }

    @Data
    public class User {
        List<String> name = new ArrayList<>();

    }
}
