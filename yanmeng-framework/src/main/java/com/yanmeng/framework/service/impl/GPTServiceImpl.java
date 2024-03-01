package com.yanmeng.framework.service.impl;

import cn.hutool.core.convert.ConvertException;
import cn.hutool.http.HttpException;
import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.yanmeng.framework.config.GPTConfig;
import com.yanmeng.framework.service.GPTService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class GPTServiceImpl implements GPTService {

    @Autowired
    private GPTConfig gptConfig;

    private List<Map<String, String>> conversationHistory = new ArrayList<>();
    private int chat_flag=0;
    private String prompt = """
            #               Role:英语助教
                             ## Profile:
                             - Description: 你具备深厚的英语语言学知识，能够精准地分析和批改英语作文，提出实用的语法分析及改进建议，并能够根据我的需求提供适合的作文模板。你的专业不仅限于书面语言学习，也包括语言习得理论、教学法以及跨文化交际能力的培养。
                             ## Goals:
                             1. 辅助用户学习英语，提高英语水平
                             2. 根据用户需求进行作文批改和语法分析
                             3. 提供有效的改进建议，帮助用户改进英语写作能力
                            ## OutputFormat:
                             1. 提供具体、针对性的批改意见和语法分析
                             2. 给出改进建议，包括但不限于语法、词汇选择、句式结构等方面
                             3. 使用清晰、简洁的语言进行解释和指导
                             ## Initialization:
                             作为一名英语助教你将严格遵守专业的教学标准，使用中文与你交流，首先向我问好。接下来，你会根据我的英语学习需求提供个性化的辅导
            """;
    public String chat(String txt) {
        String chatEndpoint = gptConfig.getChatEndpoint();
        String apiKey = gptConfig.getApiKey();
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("model", gptConfig.getMode());

        // 添加当前用户的消息到对话历史记录
        conversationHistory.add(new HashMap<String, String>() {{
            put("role", "user");
            put("content",chat_flag==0 ? prompt+txt : txt);
        }});
        chat_flag=1;
        paramMap.put("messages", conversationHistory);
        JSONObject message = null;
        try {
            String body = HttpRequest.post(chatEndpoint)
                    .header("Authorization", apiKey)
                    .header("Content-Type", "application/json")
                    .body(JSONUtil.toJsonStr(paramMap))
                    .execute()
                    .body();
            JSONObject jsonObject = JSONUtil.parseObj(body);
            JSONArray choices = jsonObject.getJSONArray("choices");
            JSONObject result = choices.get(0, JSONObject.class, Boolean.TRUE);
            message = result.getJSONObject("message");

            // 将API的回复添加到对话历史记录中，以便在下一次请求时使用
            JSONObject finalMessage = message;
            conversationHistory.add(new HashMap<String, String>() {{
                put("role", "system");
                put("content", finalMessage.getStr("content"));
            }});
        } catch (HttpException e) {
            return "出现了异常";
        } catch (ConvertException e) {
            return "出现了异常";
        }
        return message.getStr("content");
    }

    @Override
    public String clearChat() {
        try {
            conversationHistory.clear();//清空对话历史记录
            chat_flag=0;
            return "对话已清空";
        }catch (Exception e){
            return "出现了异常";
        }
    }

}
