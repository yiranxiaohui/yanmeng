package com.yanmeng;

import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Base64;

@SpringBootTest
public class Base64ToImage {

    @Test
    public void test01() throws IOException {
        File file = new File("D:\\tmp\\psc.jpg");
//        String base64 =
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bytes = new byte[(int) file.length()];
        fileInputStream.read(bytes);
        String base64 = Base64.getEncoder().encodeToString(bytes);
        System.out.println(base64);
    }

}
