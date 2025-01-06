//package com.yanmeng.framework.mqtt;
//
//import com.alibaba.fastjson2.JSON;
//import com.yanmeng.common.domain.dto.MessageDTO;
//import com.yanmeng.common.utils.SnowflakeUtils;
//import jakarta.annotation.PostConstruct;
//import lombok.Data;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.eclipse.paho.client.mqttv3.MqttClient;
//import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
//import org.eclipse.paho.client.mqttv3.MqttException;
//import org.eclipse.paho.client.mqttv3.MqttMessage;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//@Component
//@Slf4j
//@Data
//@RequiredArgsConstructor
//public class MQTT {
//    public static MqttClient client;
//    private final Callback callback;
//    private MqttConnectOptions options;
//    @Value("${emqx.broker}")
//    private String broker;
//    @Value("${emqx.username}")
//    private String username;
//    @Value("${emqx.password}")
//    private String password;
//
//    @PostConstruct
//    public void init() {
//        try {
//            client = new MqttClient(broker, "Server_" + SnowflakeUtils.createId());
//            options = new MqttConnectOptions();
//            options.setUserName(username);
//            options.setPassword(password.toCharArray());
//            options.setCleanSession(true);
//            client.setCallback(callback);
//            client.connect(options);
//            client.subscribe("/user/online");
//            log.info("MQTT服务连接成功！");
//        } catch (MqttException e) {
//            log.error("连接MQTT服务器失败！");
//        }
//    }
//
//    public static void reconnect() {
//        try {
//            client.reconnect();
//            client.subscribe("/user/online");
//        } catch (MqttException e) {
//            log.error("重连失败！");
//        }
//    }
//
//    public static void sendMessageToUser(MessageDTO messageDTO, Long userId) {
//        String content = JSON.toJSONString(messageDTO);
//        try {
//            client.publish("/"+userId+"/chat/message", new MqttMessage(content.getBytes()));
//        } catch (MqttException e) {
//            log.error("发送失败！");
//        }
//    }
//}
