// import type { LoginResult } from "@/api/auth/types";
// import { ip } from "@/config/server";
// import { getUserId } from "@/store/user ";
// // import mqtt from "mqtt";
// import { ref } from "vue";
// import { sendMessage } from "../message";
// import connect from "./chatMessageJs"
// // import type { MqttClient } from "mqtt/*";

// // const client = ref({} as MqttClient)
// const socketTask = ref({} as UniApp.SocketTask)
// const isConnected = ref(false)

// const options = {
//     clean: true,
//     connectTimeout: 4000, // 超时时间
//     // 认证信息
//     clientId: 'emqx_test',
//     username: 'test',
//     password: '123456',
// }

// export const connect = () => {
//     const userId = getUserId();
//     const token : LoginResult = uni.getStorageSync('token');
    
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
// }

export const check_connect = () => {
    // console.log(client.value);
    // if(Object.keys(client.value).length == 0) {
    //     // connect.connect();
    //     // console.log(client.value);
    // }
}