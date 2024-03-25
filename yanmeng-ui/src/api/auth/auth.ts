import { Server } from "@/config/server";
import type { MyResult } from "@/types/request";
import request from "@/utils/request";
import type { Login } from "./types";

export const login = (data : Login) => {
	return request({
		url: '/auth/login',
		method: 'POST',
		data
	})
}

export const getAuthInfo = () => {
	return request({
		url: '/auth/info',
		method: 'GET'
	})
}

export const logout = async () => {
	await request({
		url: '/auth/logout',
		method: 'DELETE'
	});
	uni.removeStorageSync('token');
	uni.removeStorageSync('authInfo');
	uni.reLaunch({
		url: '/pages/my/login'
	});
}

export const getCaptcha = (): Promise<any> => {
	return new Promise((resolve, reject) => {
		uni.request({
			url: Server + '/auth/captcha',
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