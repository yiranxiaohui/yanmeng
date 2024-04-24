package com.yanmeng.framework.service.impl;

import cn.hutool.core.convert.ConvertException;
import cn.hutool.http.HttpException;
import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.yanmeng.common.domain.Prompt;
import com.yanmeng.framework.config.GPTConfig;
import com.yanmeng.framework.service.GPTService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class GPTServiceImpl implements GPTService {

    private GPTConfig gptConfig;

    private final List<Map<String, String>> conversationHistory = new ArrayList<>();
    private int chat_flag=0;
    private final String prompt = Prompt.ENGLISH.toString();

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
//            System.out.println("body = " + body);
            if(!StringUtils.hasText(body)) return "出现错误！";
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
