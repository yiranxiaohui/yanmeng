//package com.yanmeng.prediction.controller;
//
//import com.alibaba.fastjson2.JSON;
//import com.yanmeng.common.domain.Result;
//import com.yanmeng.common.domain.Status;
//import com.yanmeng.common.exception.GlobalException;
//import com.yanmeng.prediction.domain.PredictResult;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.core.io.ClassPathResource;
//import org.springframework.core.io.DefaultResourceLoader;
//import org.springframework.core.io.Resource;
//import org.springframework.core.io.ResourceLoader;
//import org.springframework.util.ResourceUtils;
//import org.springframework.web.bind.annotation.*;
//import reactor.core.publisher.Mono;
//
//import java.io.BufferedReader;
//import java.io.File;
//import java.io.IOException;
//import java.io.InputStreamReader;
//import java.net.URL;
//import java.util.ArrayList;
//
//@RestController
//@Slf4j
//@RequestMapping("/school")
//@RequiredArgsConstructor
//public class PredictionController {
//    private final ResourceLoader resourceLoader;
//
//    @GetMapping("/predict")
//    public Result<PredictResult> callPythonScript(@RequestParam("schoolName") String schoolName, @RequestParam("specialName") String specialName) {
//        StringBuilder response = new StringBuilder();
//        try {
//            ProcessBuilder builder = new ProcessBuilder("python", "predict.py", "school_data.json", schoolName, specialName);
//            builder.redirectErrorStream(true);
//            Process process = builder.start();
//
//            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
//            String line;
//            while ((line = reader.readLine()) != null) {
//                response.append(line).append("\n");
//            }
//            int exitCode = process.waitFor();
//            if (exitCode != 0) {
//                throw new RuntimeException("执行Python脚本出错");
//            }
//        } catch (IOException | InterruptedException e) {
//            throw new GlobalException(Status.GETERROR);
//        }
//        PredictResult predictResult = JSON.parseObject(response.toString(), PredictResult.class);
//        return Result.ok("获取成功！", predictResult);
////        return Result.ok();
//    }
//}
