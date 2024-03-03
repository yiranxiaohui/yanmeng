package com.yanmeng;

import com.yanmeng.common.config.MinioConfiguration;
import com.yanmeng.common.utils.MinioUtils;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
public class MinioTest {
    @Autowired
    private MinioUtils minioUtils;
    @Autowired
    private MinioConfiguration minioConfig;

    @Test
    public void test01(){
//        InputStream object = minioUtils.getObject(minioConfig.getBucketName(), "avatar/45714692509696.jpg");
        String url = minioUtils.getPresignedObjectUrl(minioConfig.getBucketName(), "avatar/45714692509696.jpg");
        System.out.println("url = " + url);
    }
}
