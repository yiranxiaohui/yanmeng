import { getUserId } from "@/store/user ";
import mqtt from "mqtt";
import type { MqttClient } from "mqtt";
import { ref } from "vue";

const client = ref({} as MqttClient);

const options = {
    clean: true,
    connectTimeout: 4000, // 超时时间
    // 认证信息
    clientId: 'emqx_test',
    username: 'test',
    password: '123456',
}

export const connect = () => {
    const connectUrl = 'ws://120.25.125.227:18183/mqtt'
    client.value = mqtt.connect(connectUrl, options);
    const userId = getUserId();
    client.value.publish("/user/online", ""+userId);
    client.value.subscribe("/"+userId+"/chat/message");
    client.value.on('reconnect', () => {
        console.log('正在重连:')
        console.log(client);
        if(client.value.reconnecting) {
            client.value.reconnect();
        }
    })
    
    client.value.on('error', (error: any) => {
        console.log('连接失败:', error)
    })
    
    client.value.on('message', (topic: any, message: { toString: () => any; }) => {
      console.log('收到消息：', topic, message.toString())
    })
}

export const check_connect = () => {
    console.log(client.value);
    if(Object.keys(client.value).length == 0) {
        connect();
        console.log("正在连接MQTT服务器！")
        console.log(client.value);
    }
}