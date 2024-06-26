package com.yanmeng.crawler.service.impl;

import com.alibaba.fastjson2.JSON;
import com.yanmeng.common.base.service.SchoolBaseService;
import com.yanmeng.crawler.data.SchoolData;
import com.yanmeng.crawler.service.SchoolCrawlerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class SchoolCrawlerServiceImpl implements SchoolCrawlerService {
    private final SchoolBaseService schoolBaseService;


    @Override
    public void start() {
        try {
            Path path = Paths.get("./data/school_data.json");
            String content = Files.readString(path);
            List<SchoolData> list = JSON.parseArray(content, SchoolData.class);
            System.out.println("list = " + list);
        } catch (Exception e){
            log.error(e.toString());
        }


    }
}
