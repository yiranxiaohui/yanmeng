import { Server } from "@/config/server";
import type { MyResult } from "@/types/request";

export const uploadAvatar = (filePaths : string | string []): Promise<any> => {
	return new Promise((resolve, reject) => {
		uni.uploadFile({
			url: Server + '/upload/avatar',
			filePath: filePaths[0],
			name: 'file',
			header: {
				'Authorization': 'Bearer ' + uni.getStorageSync('token')
			},
			success: (res) => {
				const myResult : MyResult = JSON.parse(res.data);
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
		})
	})
}