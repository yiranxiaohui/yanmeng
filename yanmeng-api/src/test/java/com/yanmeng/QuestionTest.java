package com.yanmeng;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson2.JSON;
import com.yanmeng.common.base.service.QuestionBaseService;
import com.yanmeng.common.base.service.QuestionOptionBaseService;
import com.yanmeng.common.base.service.SubjectBaseService;
import com.yanmeng.common.base.service.SubjectQuestionBaseService;
import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.entity.TQuestion;
import com.yanmeng.common.domain.entity.TQuestionOption;
import com.yanmeng.common.domain.entity.TSubject;
import com.yanmeng.common.domain.entity.TSubjectQuestion;
import com.yanmeng.common.utils.SnowflakeUtils;
import com.yanmeng.domain.Question;
import lombok.RequiredArgsConstructor;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;

@SpringBootTest
@RunWith(SpringRunner.class)
public class QuestionTest {
    @Autowired
    private SubjectBaseService subjectBaseService;
    @Autowired
    private SubjectQuestionBaseService subjectQuestionBaseService;
    @Autowired
    private QuestionBaseService questionBaseService;
    @Autowired
    private QuestionOptionBaseService questionOptionBaseService;

    @Test
    public void test() throws IOException {
        String url = "https://api.kaoyanvip.cn/wx/v2/recite/library/index/";
        String body = HttpRequest.get(url).execute().body();
        Result result = JSON.parseObject(body, Result.class);
        File file = new File("data.json");
        String data = JSON.toJSONString(result.getData());
//        System.out.println("data = " + data);
        Data object = JSON.parseObject(data, Data.class);
//        System.out.println("object = " + object);
        TSubject tSubject1 = TSubject.builder()
                .id(SnowflakeUtils.createId())
                .name(object.getOutlineName())
                .level(0)
                .build();
        subjectBaseService.save(tSubject1);
        object.getOutlines().forEach(i -> {
            TSubject tSubject2 = TSubject.builder()
                    .name(i.getName())
                    .id(SnowflakeUtils.createId())
                    .parentId(tSubject1.getId())
                    .level(1)
                    .build();
            subjectBaseService.save(tSubject2);
            i.getSections().forEach(j -> {
                TSubject tSubject3 = TSubject.builder()
                        .name(j.getName())
                        .id(SnowflakeUtils.createId())
                        .parentId(tSubject2.getId())
                        .level(2)
                        .build();
                subjectBaseService.save(tSubject3);
                if (j.getQuestions() != null) {
                    j.getQuestions().forEach(k -> {
                        String questionUrl = "https://api.kaoyanvip.cn/wx/v2/recite/library/question/?my_course_id=" + object.getUuid() + "&question_id=" + k + "&entry=0&chapter_id=" + j.getUnitId() + "&outline_number=" + object.getOutlineNumber();
                        String questionBody = HttpRequest.get(questionUrl).header(
                                "token", "eyJraWQiOiJ5dC1hcGkiLCJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJvcmlnX2lhdCI6MTcxMjA1MDE3MCwiYXV0aF9zeXMiOiJkZWZhdWx0IiwiaXNzIjoieXQiLCJleHAiOjE3MjA2OTAxNzA2MTAsInV1aWQiOiI0djhNdXpCNXhFTHFFaEhTQ1lDUW5DIiwiaWF0IjoxNzEyMDUwMTcwNjEwLCJ1bmlvbnV1aWQiOiI0djhNdXpCNXhFTHFFaEhTQ1lDUW5DIn0.3M4Df--hApk79HCjy9S1BM4Xmzb4nR5bOqiyQNzMxww"
                        ).execute().body();
                        System.out.println("questionBody = " + questionBody);
                        Question question = JSON.parseObject(questionBody, Question.class);
                        if (question.getCode() == 20000) {
                            Question.DataDTO.QuestionDTO dto = question.getData().getQuestion();
                            String title = dto.getTitle().replace("<p>", "").replace("</p>", "");
                            TQuestion tQuestion = TQuestion.builder()
                                    .id(SnowflakeUtils.createId())
                                    .content(title)
                                    .uploadTime(LocalDateTime.now())
                                    .updateTime(LocalDateTime.now())
                                    .build();
                            subjectQuestionBaseService.save(TSubjectQuestion.builder()
                                            .subjectId(tSubject3.getId())
                                            .questionId(tQuestion.getId())
                                    .build());
                            questionBaseService.save(tQuestion);
                            dto.getChoicesSet().forEach(l -> {
                                TQuestionOption tQuestionOption = TQuestionOption.builder()
                                        .id(SnowflakeUtils.createId())
                                        .content(l.getBody().replace("<p>", "").replace("</p>", ""))
                                        .questionId(tQuestion.getId())
                                        .isCorrect(l.getIsAnswer() == 1)
                                        .build();
                                questionOptionBaseService.save(tQuestionOption);
                            });
                        }
                    });
                }
            });
        });
    }
}

/**
 *
 * https://api.kaoyanvip.cn/wx/v2/recite/library/question/?
 * my_course_id=recite_CP000117000_trial
 * question_id=130217
 * entry=0
 * chapter_id=OT10566302
 * course_section_id=11548201
 * outline_number=CT10051204
 *
 *
 */

/**
 * {
 *     "type": "object",
 *     "properties": {
 *         "my_course_id": {
 *             "type": "string"
 *         },
 *         "question_id": {
 *             "type": "string"
 *         },
 *         "entry": {
 *             "type": "string"
 *         },
 *         "chapter_id": {
 *             "type": "string"
 *         },
 *         "course_section_id": {
 *             "type": "string"
 *         },
 *         "outline_number": {
 *             "type": "string"
 *         }
 *     },
 *     "x-apifox-orders": [
 *         "my_course_id",
 *         "question_id",
 *         "entry",
 *         "chapter_id",
 *         "course_section_id",
 *         "outline_number"
 *     ],
 *     "required": [
 *         "my_course_id",
 *         "question_id",
 *         "entry",
 *         "chapter_id",
 *         "course_section_id",
 *         "outline_number"
 *     ]
 * }
 */