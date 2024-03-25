package com.yanmeng;

import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.LineCaptcha;
import cn.hutool.core.lang.Console;
import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.OutputStream;

@SpringBootTest
public class CaptchaTest {


    @Test
    public void test01(){
        //定义图形验证码的长和宽
        LineCaptcha lineCaptcha = CaptchaUtil.createLineCaptcha(200, 100);
        Console.log(lineCaptcha.getCode());
    }

    @Test
    public void test02(){
        //定义图形验证码的长和宽
        LineCaptcha lineCaptcha = CaptchaUtil.createLineCaptcha(200, 100);
//        OutputStream out = null;
        System.out.println("lineCaptcha.getImageBase64Data() = " + lineCaptcha.getImageBase64Data());
        String imageBase64 = lineCaptcha.getImageBase64();
        System.out.println("imageBase64 = " + imageBase64);
//        lineCaptcha.write(OutputStream.nullOutputStream());
//        out.
    }

}
