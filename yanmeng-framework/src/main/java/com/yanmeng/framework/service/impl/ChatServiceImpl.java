package com.yanmeng.framework.service.impl;

import com.alibaba.fastjson2.JSON;
import com.yanmeng.common.domain.ChatRecord;
import com.yanmeng.common.domain.dto.ChatResponseDTO;
import com.yanmeng.common.domain.dto.HistoryItem;
import com.yanmeng.common.mapper.ChatRecordMapper;
import com.yanmeng.common.utils.HttpUtils;
import com.yanmeng.framework.config.GPTConfig;
import com.yanmeng.framework.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final ChatRecordMapper chatRecordMapper;
    private final GPTConfig gptConfig;

    @Override
    public ChatResponseDTO chatWithDatabase(String sessionId, String content) {

//        List<HistoryItem> historySum = chatRecordMapper.selectBySessionId(sessionId);
        List<HistoryItem> historySum = new ArrayList<>();
        // 构建请求参数
        Map<String, Object> requestObj = new HashMap<>();
        requestObj.put("query", content);
        requestObj.put("knowledge_base_name", gptConfig.getKnowledgeBaseName());
        requestObj.put("top_k", gptConfig.getMaxChatNum());
        requestObj.put("score_threshold", 0.6);
        // 假设HistoryItem类已经按照需要存在，有role和content字段
        List<Map<String, String>> history = new ArrayList<>();
        for (HistoryItem historyItem : historySum) {
            if (historyItem.getContent() != null && historyItem.getRole() != null) {
                Map<String, String> itemMap = new HashMap<>();
                // 这里假设role字段应该是"user"或"assistant"，而content包含实际内容
                itemMap.put("role", historyItem.getRole());
                itemMap.put("content", historyItem.getContent());
                history.add(itemMap);
            }
        }

        // 将历史对象列表添加到请求对象中
        requestObj.put("history", history);

        // 使用FastJSON将转换后的List<HistoryItemTransformed>转换为JSON字符串
         requestObj.put("history", JSON.toJSON(history));
        requestObj.put("stream", false);
        requestObj.put("model_name", gptConfig.getLangchainMode());
        requestObj.put("temperature", gptConfig.getTemperature());
        requestObj.put("max_tokens", gptConfig.getMaxTokens());
        requestObj.put("prompt_name", "default");

        ChatRecord userRecord = new ChatRecord();
        userRecord.setSessionId(sessionId);
        userRecord.setRole("user");
        userRecord.setContent(content);
        userRecord.setTimestamp(new Timestamp(System.currentTimeMillis()));
//        chatRecordMapper.insert(userRecord);

        // 调用API
        ChatResponseDTO response = HttpUtils.chatWithAssistant(gptConfig.getLangchainUrl()+"/chat/knowledge_base_chat", requestObj);
        response.setSessionId(sessionId);

        // 保存聊天记录
        ChatRecord assistantRecord = new ChatRecord();
        assistantRecord.setSessionId(sessionId);
        assistantRecord.setRole("assistant");
        assistantRecord.setContent(response.getContent());
        assistantRecord.setTimestamp(new Timestamp(System.currentTimeMillis()));
//        chatRecordMapper.insert(assistantRecord);

        return response;
    }
}
