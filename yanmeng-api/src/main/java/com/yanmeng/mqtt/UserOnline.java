//package com.yanmeng.mqtt;
//
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.eclipse.paho.client.mqttv3.MqttException;
//import org.springframework.stereotype.Component;
//
//@Component
////@RequiredArgsConstructor
//@Slf4j
//public class UserOnline {
////    private final MQTT mqtt;
//
//    public void init(String userInfo) {
//        String topic = "";
//        try {
//            long userId = Long.parseLong(userInfo);
//            topic = "/"+userId+"/chat/message";
//            log.info(topic);
//            MQTT.client.subscribe(topic);
//        } catch (MqttException e) {
//            log.error("订阅"+topic+"失败！");
//        }
//    }
//}
