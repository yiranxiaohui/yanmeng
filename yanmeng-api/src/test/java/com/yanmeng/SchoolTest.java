package com.yanmeng;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson2.JSON;
import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.impl.SchoolBaseServiceImpl;
import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.entity.TSchool;
import com.yanmeng.common.utils.SnowflakeUtils;
import lombok.Data;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.io.IOException;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = {YanmengApplication.class})
//@Slf4j
//@RequiredArgsConstructor
public class SchoolTest {
//    private final SchoolBaseService schoolBaseService = new SchoolBaseServiceImpl();
    @Autowired
    private SchoolBaseServiceImpl schoolBaseService;

    @Test
    public void test01() throws IOException {
//        String url = "https://api.kaoyanvip.cn/ytky/v2/school";
//        String url = "http://localhost:8080/ping";
//        OkHttpClient client = new OkHttpClient();
//        Request request = new Request.Builder()
//                .url(url)
//                .get()
//                .build();
//        Call call = client.newCall(request);
//        call.enqueue(new Callback() {
//            @Override
//            public void onFailure(@NotNull Call call, @NotNull IOException e) {
//
//            }
//
//            @Override
//            public void onResponse(@NotNull Call call, @NotNull Response response) throws IOException {
//                log.info(response.body().string());
//            }
//        });

    }

    @Test
    public void test02() throws IOException {
        for(int n = 1; n < 2; n++){
            String url = "https://api.kaoyanvip.cn/ytky/v2/school/?type=" + n;
            String body = HttpRequest.get(url).execute().body();
            Result result = JSON.parseObject(body, Result.class);
            String jsonString = JSON.toJSONString(result.getData());
            List<School> schoolList = JSON.parseArray(jsonString, School.class);
            schoolList.forEach(i -> {
                TSchool school = TSchool.builder()
                        .id(SnowflakeUtils.createId())
                        .level(i.level)
                        .name(i.name)
                        .alpha(i.alpha)
                        .type(i.get_level_display)
                        .build();
                long count = schoolBaseService.count(new QueryWrapper().eq("name", school.getName()));
                if(count < 1){
                    schoolBaseService.save(school);
                }
            });
        }
    }

    @Data
    public static class School {
        private String uuid;
        private Integer level;
        private String code;
        private String name;
        private String alpha;
        private String get_level_display;
    }

}
