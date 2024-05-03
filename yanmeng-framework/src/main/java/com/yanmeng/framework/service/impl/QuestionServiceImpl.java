package com.yanmeng.framework.service.impl;

import cn.hutool.core.convert.ConvertException;
import cn.hutool.http.HttpException;
import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.*;
import com.yanmeng.framework.service.UserQuestionErrorBaseService;
import com.yanmeng.common.domain.Prompt;
import com.yanmeng.common.domain.Status;
import com.yanmeng.common.domain.dto.Question;
import com.yanmeng.common.domain.dto.QuestionErrorDTO;
import com.yanmeng.common.domain.entity.*;
import com.yanmeng.common.exception.GlobalException;
import com.yanmeng.common.mapper.QuestionMapper;
import com.yanmeng.common.utils.ObjectUtils;
import com.yanmeng.framework.config.GPTConfig;
import com.yanmeng.framework.service.QuestionService;
import com.yanmeng.framework.service.UserQuestionErrorBaseService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class QuestionServiceImpl implements QuestionService {

    private final GPTConfig gptConfig;
    @Resource
    private QuestionMapper questionMapper;

    private final HttpServletRequest request;
    private final QuestionBaseService questionBaseService;
    private final QuestionOptionBaseService questionOptionBaseService;
    private final TagQuestionBaseService tagQuestionBaseService;
    private final TagBaseService tagBaseService;
    private final SubjectQuestionBaseService subjectQuestionBaseService;
    private final UserQuestionErrorBaseService userQuestionErrorBaseService;
    private final String ErrorAnalysisExpert = Prompt.ErrorAnalysisExpert.getPrompt();
    private final String ErrorAnalysisSummary = Prompt.ErrorAnalysisSummary.getPrompt();
    private final List<Map<String, String>> conversationHistory = new ArrayList<>();


    @Override
    public List<Question> getQuestionList() {
        List<Question> questionList = new ArrayList<>();
        List<TQuestion> tQuestionList = questionBaseService.list();
        tQuestionList.forEach(i -> {
            List<TQuestionOption> tQuestionOptionList = questionOptionBaseService.list(new QueryWrapper().eq("question_id", i.getId()));
            questionList.add(ObjectUtils.toQuestion(i, tQuestionOptionList));
        });
        return questionList;
    }

    @Override
    public List<Question> getQuestionListByTagId(Long tagId) {
        List<Question> questionList = new ArrayList<>();
        List<TTagQuestion> list = tagQuestionBaseService.list(new QueryWrapper().eq("tag_id", tagId));
        List<Long> questionIdList = list.stream().map(TTagQuestion::getQuestionId).collect(Collectors.toList());
        List<TQuestion> tQuestionList = questionBaseService.listByIds(questionIdList);
        tQuestionList.forEach(i -> {
            List<TQuestionOption> tQuestionOptionList = questionOptionBaseService.list(new QueryWrapper().eq("question_id", i.getId()));
            questionList.add(ObjectUtils.toQuestion(i, tQuestionOptionList));
        });
        return questionList;
    }

    @Override
    public List<TTag> getTagList() {
        List<TTagQuestion> list = tagQuestionBaseService.list();
        if(!CollectionUtils.isEmpty(list)){
            Set<Long> tagSet = list.stream().map(TTagQuestion::getTagId).collect(Collectors.toSet());
            List<TTag> tTags = tagBaseService.listByIds(tagSet);
            return tTags;
        }
        return null;
    }

    @Override
    public List<Question> getQuestionListBySubjectId(Long subjectId) {
        List<Question> questionList = new ArrayList<>();
        List<TSubjectQuestion> list = subjectQuestionBaseService.list(new QueryWrapper().eq("subject_id", subjectId));
        List<Long> questionIdList = list.stream().map(TSubjectQuestion::getQuestionId).collect(Collectors.toList());
        if(CollectionUtils.isEmpty(questionIdList)) throw new GlobalException(Status.SUBJECTNOTFOUND);
        List<TQuestion> tQuestionList = questionBaseService.listByIds(questionIdList);
        tQuestionList.forEach(i -> {
            List<TQuestionOption> tQuestionOptionList = questionOptionBaseService.list(new QueryWrapper().eq("question_id", i.getId()));
            questionList.add(ObjectUtils.toQuestion(i, tQuestionOptionList));
        });
        return questionList;
    }

    @Override
    public String addError(TUserQuestionError error) {

        Long userId = (Long) request.getAttribute("userId");
        error.setUserId(userId);
        error.setTime(LocalDateTime.now());

//        QuestionErrorDTO questionError = userQuestionErrorBaseService.getQuestionError(error.getQuestionId(), error.getOptionId(), error.getUserId());
//        String jsonStr = JSONUtil.toJsonStr(questionError);

        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("model","gpt-3.5-turbo");
        conversationHistory.add(new HashMap<String, String>() {{
            put("role", "user");
//            put("content",ErrorAnalysisExpert+jsonStr);
        }});
        paramMap.put("messages", conversationHistory);
        JSONObject message = null;
        try {
            String body = HttpRequest.post(gptConfig.getChatEndpoint())
                    .header("Authorization", gptConfig.getApiKey())
                    .header("Content-Type", "application/json")
                    .body(JSONUtil.toJsonStr(paramMap))
                    .execute()
                    .body();
            JSONObject jsonObject = JSONUtil.parseObj(body);
            JSONArray choices = jsonObject.getJSONArray("choices");
            JSONObject result = choices.get(0, JSONObject.class, Boolean.TRUE);
            message = result.getJSONObject("message");//获取返回的消息
            log.info("错误分析:{}", message);
        } catch (
                HttpException | ConvertException e) {
            return "出现了异常";
        }
        String str = message.getStr("content");//获取返回的消息内容
        error.setErrorAnalysis(str);
        boolean save = userQuestionErrorBaseService.save(error);
        if(!save) throw new GlobalException(Status.SAVEERROR);
        return str;

    }

    @Override
    public String reviewError() {
        Long userId = (Long) request.getAttribute("userId");
        List<TUserQuestionError> list = userQuestionErrorBaseService.list(new QueryWrapper().eq("user_id", userId));
        List<QuestionErrorDTO> questionErrorDTOList = new ArrayList<>();
        list.forEach(i -> {
//            QuestionErrorDTO questionError = userQuestionErrorBaseService.getQuestionError(i.getQuestionId(), i.getOptionId(), i.getUserId());
//            questionErrorDTOList.add(questionError);
        });
        String jsonStr = JSONUtil.toJsonStr(questionErrorDTOList);
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("model",gptConfig.getMode());
        conversationHistory.add(new HashMap<String, String>() {{
            put("role", "user");
            put("content",ErrorAnalysisSummary+jsonStr);
        }});
        paramMap.put("messages", conversationHistory);
        JSONObject message = null;
        try {
            String body = HttpRequest.post(gptConfig.getChatEndpoint())
                    .header("Authorization", gptConfig.getApiKey())
                    .header("Content-Type", "application/json")
                    .body(JSONUtil.toJsonStr(paramMap))
                    .execute()
                    .body();
            JSONObject jsonObject = JSONUtil.parseObj(body);
            JSONArray choices = jsonObject.getJSONArray("choices");
            JSONObject result = choices.get(0, JSONObject.class, Boolean.TRUE);
            message = result.getJSONObject("message");//获取返回的消息
            log.info("错误分析总结:{}", message);
        } catch (
                HttpException | ConvertException e) {
            return "出现了异常";
        }
        String str = message.getStr("content");//获取返回的消息内容
//        questionBaseService.reviewError(userId,"政治",str);
        return str;
    }
}
