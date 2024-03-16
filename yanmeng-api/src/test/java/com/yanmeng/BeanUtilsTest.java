package com.yanmeng;

import com.alibaba.fastjson2.JSON;
import com.yanmeng.common.domain.dto.UserDTO;
import com.yanmeng.security.domain.model.LoginUser;
import org.junit.Test;
import org.springframework.beans.BeanUtils;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class BeanUtilsTest {

    @Test
    public void test01(){
        LoginUser loginUser = new LoginUser();
        loginUser.setUserId(11111L);
        String jsonString = JSON.toJSONString(loginUser);
        System.out.println("jsonString = " + jsonString);
        UserDTO userDTO = JSON.parseObject(jsonString, UserDTO.class);
//        BeanUtils.copyProperties(loginUser, userDTO);
        System.out.println("userDTO = " + userDTO);
    }

}
