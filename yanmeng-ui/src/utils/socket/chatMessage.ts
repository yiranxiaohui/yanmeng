import type { LoginResult } from "@/api/auth/types";
import { ip } from "@/config/server";
import { getUserId } from "@/store/user ";
// import mqtt from "mqtt";
import { ref } from "vue";
import { sendMessage } from "../message";

const socketTask = ref({} as UniApp.SocketTask)
const isConnected = ref(false)

const options = {
    clean: true,
    connectTimeout: 4000, // 超时时间
    // 认证信息
    clientId: 'emqx_test',
    username: 'test',
    password: '123456',
}

export const connect = () => {
    const userId = getUserId();
    const token : LoginResult = uni.getStorageSync('token');
    // socketTask.value = uni.connectSocket({
    //     url: 'ws://'+ip+'/'+userId+'/chat/websocket',
    //     header: {
    //         'content-type': 'application/json',
    //         // 'Authorization': token.tokenType + " " + token.accessToken
    //     },
    //     method: 'GET',
    //     success: () => {
    //         console.log("连接成功！")
    //         isConnected.value = true;
    //     },
    //     complete: ()=> {}
    // });
    // socketTask.value.onMessage((message) => {
    //     console.log(message);
    //     sendMessage();
    // })
    // client.value = mqtt.connect(connectUrl, options);
//     client.value.publish("/user/online", ""+userId);
//     client.value.subscribe("/"+userId+"/chat/message");
//     client.value.on('reconnect', () => {
//         console.log('正在重连:')
//         console.log(client);
//         if(client.value.reconnecting) {
//             client.value.reconnect();
//         }
//     })
    
//     client.value.on('error', (error: any) => {
//         console.log('连接失败:', error)
//     })
    
//     client.value.on('message', (topic: any, message: { toString: () => any; }) => {
//       console.log('收到消息：', topic, message.toString())
//       sendMessage();
//     })
}

export const check_connect = () => {
    console.log(socketTask.value);
    if(Object.keys(socketTask.value).length == 0) {
        connect();
        // console.log(client.value);
    }
}