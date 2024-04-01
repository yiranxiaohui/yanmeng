import request from "@/utils/request";
import type { Login, RegisterInfo } from "./types";

export const login = (data : Login) => {
	return request({
		url: '/auth/login',
		method: 'POST',
		data
	})
}

export const register = (data : RegisterInfo) => {
	return request({
		url: '/auth/register',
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

export const getCaptcha = () => {
	return request({
		url: '/auth/captcha',
		method: 'GET'
	})
}