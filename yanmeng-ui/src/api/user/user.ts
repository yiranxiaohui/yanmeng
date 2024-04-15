import { Server } from "@/config/server";
import type { MyResult } from "@/types/request";
import request from "@/utils/request";

export const getUserInfo = () => {
	return request({
		url: '/user/info',
		method: 'GET',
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

export const setUserSchoolBySchoolId = (schoolId: string) => {
    return request({
        url: '/user/school',
        method: 'PUT',
		data: {
			'schoolId': schoolId
		}
    })
}