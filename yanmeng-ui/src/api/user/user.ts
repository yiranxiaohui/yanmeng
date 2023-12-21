import { Server } from "@/config/server";
import type { MyResult } from "@/types/request";

export const userInfo = (): Promise<any> => {
	return new Promise((resolve, reject) => {
		uni.request({
			header: {
				'Authorization': 'Bearer ' + uni.getStorageSync('token')
			},
			url: Server + '/user/info',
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

export const getUserAvatar = (): Promise<any> => {
	return new Promise((resolve, reject) => {
		uni.request({
			header: {
				'Authorization': 'Bearer ' + uni.getStorageSync('token')
			},
			url: Server + '/user/avatar',
			method: 'GET',
			success: (res) => {
                const myResult: MyResult = res.data as MyResult;
                resolve(myResult.data);
			},
			fail: (err) => {
				console.error(err);
				reject(err);
			}
		});
	})
}