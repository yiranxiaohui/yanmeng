package com.yanmeng.controller.chat;

import com.yanmeng.common.domain.Result;
import com.yanmeng.common.domain.dto.MessageDTO;
import com.yanmeng.common.domain.entity.TSessionMessage;
import com.yanmeng.framework.service.MessageService;
import com.yanmeng.mqtt.MQTT;
import com.yanmeng.socket.ChatMessageSocket;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chat/message")
@RequiredArgsConstructor
@Slf4j
public class MessageController {
    private final MessageService messageService;

    @PostMapping("/send")
    public Result<String> sendMessage(@RequestBody MessageDTO message) {
        if(message.getContent().isEmpty()) return Result.fail("发送失败！");
        messageService.sendMessage(message);
//        ChatMessageSocket.sendMessage(""+message.getOppositeId(), message.getContent());
//            MQTT.client.publish("/"+message.getOppositeId()+"/chat/message", new MqttMessage(message.getContent().getBytes()));
        log.info("发送成功！");
        return Result.ok("发送成功！");
    }

    @GetMapping("/list")
    public Result<List<TSessionMessage>> getMessageList(@RequestParam("sessionId") Long sessionId) {
        List<TSessionMessage> messageList = messageService.getMessageList(sessionId);
        return Result.ok("获取成功！", messageList);
    }

}
