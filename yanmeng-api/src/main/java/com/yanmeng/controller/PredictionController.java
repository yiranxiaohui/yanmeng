package com.yanmeng.controller;

import com.yanmeng.common.domain.Result;
import com.yanmeng.framework.domain.dto.PredictResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ResourceLoader;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.ArrayList;

@RestController
@Slf4j
@RequestMapping("/school")
@RequiredArgsConstructor
public class PredictionController {

    @GetMapping("/predict")
    public Result<PredictResult> callPythonScript(@RequestParam("schoolName") String schoolName, @RequestParam("specialName") String specialName) {
        WebClient webClient = WebClient.create();
        Result<ArrayList<Long>> result = new Result<>();
        Mono<PredictResult> mono = webClient.get()
                .uri("http://120.25.125.227:16800/school/predict?school_name="+schoolName+"&special_name="+specialName)
                .retrieve()
                .bodyToMono(PredictResult.class);
        PredictResult predictResult = mono.block();
        return Result.ok("获取成功！", predictResult);
    }
}
