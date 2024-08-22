//package com.yanmeng.mqtt;
//
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
//import org.eclipse.paho.client.mqttv3.MqttCallback;
//import org.eclipse.paho.client.mqttv3.MqttMessage;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Lazy;
//import org.springframework.stereotype.Component;
//
//@Component
//@Slf4j
//@Lazy
//@RequiredArgsConstructor
//public class Callback implements MqttCallback {
//    private final UserOnline userOnline;
//
//    @Override
//    public void connectionLost(Throwable throwable) {
//        log.error("MQTT服务断连，下面进行重连！");
//        MQTT.reconnect();
//    }
//
//    @Override
//    public void messageArrived(String topic, MqttMessage mqttMessage) throws Exception {
//        String msg = new String(mqttMessage.getPayload());
//        if(topic.equals("/user/online")) {
//            Thread thread = new Thread(() -> {
//                userOnline.init(msg);
//            });
//            thread.start();
//        }
//        log.info(topic, msg);
//    }
//
//    @Override
//    public void deliveryComplete(IMqttDeliveryToken iMqttDeliveryToken) {
//        log.info(iMqttDeliveryToken.toString());
//    }
//}
