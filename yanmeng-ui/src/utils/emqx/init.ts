import mqtt from "mqtt";
import { getClient, setClient } from "./store";
import { getAuthInfo, getUserId } from "@/store/user ";
import { addMessage } from "@/store/message";

const url = "ws://120.25.125.227:8083/mqtt"
const options = {
  clean: true,
  connectTimeout: 4000,
  clientId: 'emqx_test',
  username: 'emqx_test',
  password: 'emqx_test',
}

export const init = () => {
	const client = getClient();
	if(client.connected) {

	} else {
		const userId = getUserId() || 'emqx_test';
		options.clientId = userId;
		options.username = userId;
		options.password = userId;
		console.log(options);
		const client = mqtt.connect(url, options);
		client.on('connect', () => {
			console.log('MQTT连接成功！');
		})
	
		client.on('reconnect', () => {
			console.log('正在重连:')
			if(!client.reconnecting){
				client.reconnect();
			}
		})
		
		client.on('error', (error) => {
			console.log('连接失败:', error)
		})
		
		client.on('message', (topic, message) => {
			console.log('收到消息：', topic, message.toString())
			if (topic.endsWith("/chat/message")) {
				const msg = JSON.parse(message.toString());
				addMessage(msg);
			}
		})
		client.subscribe("/55946830428639232/chat/message");
		setClient(client);
	}
}