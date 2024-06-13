package com.yanmeng.framework.service.impl;

import cn.hutool.core.convert.ConvertException;
import cn.hutool.http.HttpException;
import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.mybatisflex.core.query.QueryWrapper;
import com.yanmeng.common.base.service.*;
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
    public List<Question> getQuestionList() {
        List<TQuestion> tQuestionList = questionBaseService.list();
        return tQuestionList.stream()
                .map(this::convertToQuestion)
                .collect(Collectors.toList());
    }

    private Question convertToQuestion(TQuestion tQuestion) {
        List<TQuestionOption> tQuestionOptionList = questionOptionBaseService.list(new QueryWrapper().eq("question_id", tQuestion.getId()));
        return ObjectUtils.toQuestion(tQuestion, tQuestionOptionList);
    }

    @Override
    public String addError(TUserQuestionError error) {
        Long userId = (Long) request.getAttribute("userId");
        error.setUserId(userId);
        error.setTime(LocalDateTime.now());
        String jsonStr = JSONUtil.toJsonStr(error);
        String response = sendGPTRequest(ErrorAnalysisExpert, jsonStr);
        error.setErrorAnalysis(response);
        boolean save = userQuestionErrorBaseService.save(error);
        if (!save) {
            throw new GlobalException(Status.SAVEERROR);
        }
        return response;
    }

    /**
     * 总结分析用户错题
     * @return
     */
    @Override
    public String reviewError() {
        Long userId = (Long) request.getAttribute("userId");
//        userId = 56000732842823680L;
        List<TUserQuestionError> errorList = userQuestionErrorBaseService.list(new QueryWrapper().eq("user_id", userId));
        List<QuestionErrorDTO> questionErrorDTOList = errorList.stream()
                .map(this::convertToQuestionErrorDTO)
                .collect(Collectors.toList());

        String jsonStr = JSONUtil.toJsonStr(questionErrorDTOList);
        return sendGPTRequest(ErrorAnalysisSummary, jsonStr);
    }

    /**
     * 发送错题数据GPT请求
     * @param prompt
     * @param data
     * @return
     */
    private String sendGPTRequest(String prompt, String data) {
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("model","gpt-3.5-turbo-16k");
        conversationHistory.add(new HashMap<String, String>() {{
            put("role", "user");
            put("content",prompt+data);
        }});
        log.info("请求参数:{}", JSONUtil.toJsonStr(paramMap));
        paramMap.put("messages", conversationHistory);
        log.info("请求参数:{}", JSONUtil.toJsonStr(paramMap));
        JSONObject message = null;
        try {
            String body = HttpRequest.post("https://api.xty.app/v1/chat/completions")
                    .header("Authorization", "sk-n8eOIgTlC6xie7VO9793Da89BdF04bEc9b474b3a9500Db88")
                    .header("Content-Type", "application/json")
                    .body(JSONUtil.toJsonStr(paramMap))
                    .execute()
                    .body();
            JSONObject jsonObject = JSONUtil.parseObj(body);
            JSONArray choices = jsonObject.getJSONArray("choices");
            JSONObject result = choices.get(0, JSONObject.class, Boolean.TRUE);
            message = result.getJSONObject("message");
            log.info("错误分析:{}", message);
        } catch (
                HttpException | ConvertException e) {
            return "出现了异常";
        }
        return message.getStr("content");//获取返回的消息内容
    }

    /**
     * 转换错题数据
     * @param error
     * @return
     */
    private QuestionErrorDTO convertToQuestionErrorDTO(TUserQuestionError error) {
        QuestionErrorDTO questionError = new QuestionErrorDTO();
        TQuestion question = questionBaseService.getById(error.getQuestionId());
        questionError.setQuestion(question.getContent());

        List<TQuestionOption> options = questionOptionBaseService.list(new QueryWrapper().eq("question_id", error.getQuestionId()));
        options.forEach(option -> {
            if (option.getId().equals(error.getOptionId())) {
                questionError.setWrongOption(option.getContent());
            }
            if (option.getIsCorrect()) {
                questionError.setCorrectOption(option.getContent());
            }
        });
        return questionError;
    }

    /**
     * 获取错题列表
     * @return
     */
    @Override
    public List<QuestionErrorDTO> getErrorList() {
        Long userId = (Long) request.getAttribute("userId");
//        userId = 56000732842823680L;
        List<TUserQuestionError> errorList = userQuestionErrorBaseService.list(new QueryWrapper().eq("user_id", userId));
        return errorList.stream()
                .map(this::convertToQuestionErrorDTO)
                .collect(Collectors.toList());
    }
}

