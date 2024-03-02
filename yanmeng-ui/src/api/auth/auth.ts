import { Server } from "@/config/server";
import type { MyResult } from "@/types/request";

export const login = (username : string, password : string): Promise<any> => {
	return new Promise((resolve, reject) => {
		uni.request({
			url: Server + '/auth/login',
            data: {
                'username': username,
                'password': password
            },
			method: 'POST',
			success: (res) => {
                const myResult: MyResult = res.data as MyResult;
                uni.showToast({
                    title: myResult.msg,
                    duration: 2000
                });
                resolve(myResult);
			},
			fail: (err) => {
				console.error(err);
				reject(err);
			}
		});
	})
}

export const logout = (): Promise<any> => {
	return new Promise((resolve, reject) => {
		uni.request({
			url: Server + '/auth/logout',
            header: {
				'Authorization': 'Bearer ' + uni.getStorageSync('token')
			},
			method: 'POST',
			success: (res) => {
                const myResult: MyResult = res.data as MyResult;
                uni.showToast({
                    title: myResult.msg,
                    duration: 2000
                });
                resolve(myResult.data);
			},
			fail: (err) => {
				console.error(err);
				reject(err);
			}
		});
	})
}