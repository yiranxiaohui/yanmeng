package com.yanmeng;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson2.JSON;
import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.impl.SchoolBaseServiceImpl;
import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.entity.TSchool;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.domain.School;
import com.yanmeng.domain.SchoolInfo;
import lombok.Data;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.ObjectUtils;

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
//        for(int n = 1; n < 2; n++){
//            String url = "https://api.kaoyanvip.cn/ytky/v2/school/?type=" + n;
//            String body = HttpRequest.get(url).execute().body();
//            Result result = JSON.parseObject(body, Result.class);
//            String jsonString = JSON.toJSONString(result.getData());
//            List<School> schoolList = JSON.parseArray(jsonString, School.class);
//            schoolList.forEach(i -> {
//                TSchool school = TSchool.builder()
//                        .id(SnowflakeUtils.createId())
//                        .level(i.level)
//                        .name(i.name)
//                        .alpha(i.alpha)
//                        .type(i.get_level_display)
//                        .build();
//                long count = schoolBaseService.count(new QueryWrapper().eq("name", school.getName()));
//                if(count < 1){
//                    schoolBaseService.save(school);
//                }
//            });
//        }
    }

    @Test
    public void test03(){
        String url = "https://api.kaoyanvip.cn/wx/v1/rcmd/search/school/?page=1&size=878";
        String body = HttpRequest.get(url).execute().body();
//        System.out.println("body = " + body);
//        Result result = JSON.parseObject(body, Result.class);
//        String data = JSON.toJSONString(result.getData());
        School school = JSON.parseObject(body, School.class);
//        System.out.println("school = " + school);

        school.getData().getResults().forEach(i -> {
            String info = "https://api.kaoyanvip.cn/wx/v1/rcmd/search/school/intro/?code="+i.getCode();
            String data = HttpRequest.get(info).execute().body();
            SchoolInfo schoolInfo = JSON.parseObject(data, SchoolInfo.class);
            SchoolInfo.DataDTO infoData = schoolInfo.getData();
            TSchool tSchool = schoolBaseService.getOne(new QueryWrapper().eq("name", i.getName()));
            if(!ObjectUtils.isEmpty(tSchool)){
                tSchool.setIntroduction(infoData.getIntroduction().replace("<p>","").replace("</p>", ""));
                tSchool.setScholarship(infoData.getScholarship());
                tSchool.setIsGraduateSchool(true);
                tSchool.setBadgeUrl(i.getBadge_url());
                tSchool.setProvince(i.getProvince());
                tSchool.setIs985(false);
                tSchool.setIs211(false);
                tSchool.setIsGood(false);
                i.getLevel().forEach(j -> {
                    switch (j) {
                        case "985工程" -> tSchool.setIs985(true);
                        case "211工程" -> tSchool.setIs211(true);
                        case "双一流" -> tSchool.setIsGood(true);
                        case "双非院校" -> {
                            tSchool.setIs985(false);
                            tSchool.setIs211(false);
                            tSchool.setIsGood(false);
                        }
                    }
                });
                schoolBaseService.updateById(tSchool);
            }

        });
    }

//    @Data
//    public static class School {
//        private String uuid;
////        private Integer level;
//        private String code;
//        private String name;
//        private String alpha;
//        private String get_level_display;
//        private String province;
//        private String badge_url;
//        private List<String> level;
//    }

}
