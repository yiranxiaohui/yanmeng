import { Server } from "@/config/server";
import type { MyResult } from "@/types/request";

export const getChatData = (question: string): Promise<any> => {
	return new Promise((resolve, reject) => {
		uni.request({
			header: {
				'Authorization': 'Bearer ' + uni.getStorageSync('token')
			},
			url: Server + '/chat',
            data: {
                q: question
            },
			method: 'GET',
			success: (res) => {
                const myResult: MyResult = res.data as MyResult;
                resolve(myResult);
			},
			fail: (err) => {
				console.error(err);
				reject(err);
			}
		});
	})
}

export const sendMessage = (question: string): Promise<any> => {
	return new Promise((resolve, reject) => {
		uni.request({
			header: {
				'Authorization': 'Bearer ' + uni.getStorageSync('token')
			},
			url: Server + '/chat/socket',
            data: {
                'q': question
            },
			method: 'GET',
			success: (res) => {
                const myResult: MyResult = res.data as MyResult;
                resolve(myResult);
			},
			fail: (err) => {
				console.error(err);
				reject(err);
			}
		});
	})
}