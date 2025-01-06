//package com.yanmeng.framework.mqtt;
//
//import lombok.extern.slf4j.Slf4j;
//import org.eclipse.paho.client.mqttv3.MqttException;
//import org.springframework.stereotype.Component;
//
//@Component
//@Slf4j
//public class UserOnline {
//
//    public void init(String userInfo) {
//        String topic = "";
//        try {
//            long userId = Long.parseLong(userInfo);
//            topic = "/"+userId+"/chat/message";
//            log.info(topic);
//            MQTT.client.subscribe(topic);
//        } catch (MqttException e) {
//            log.error("订阅{}失败！", topic);
//        }
//    }
//}
