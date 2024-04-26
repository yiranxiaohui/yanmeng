package com.yanmeng;

import com.yanmeng.security.utils.PermUtils;
import lombok.Data;
import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.*;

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
    @Test
    public void test02(){
        Set<String> perms = new HashSet<>();
        perms.add("user");
        perms.add("role:edit");
        boolean verify = PermUtils.verify("/user/edit", perms);
        System.out.println("verify = " + verify);
    }

    @Data
    public class User {
        List<String> name = new ArrayList<>();

    }
}
