import { Server } from "@/config/server";
import type { MyResult } from "@/types/request";

export const uploadAvatar = (image : File): Promise<any> => {
	return new Promise((resolve, reject) => {
		const reader = new FileReader();

		reader.readAsDataURL(image);

		reader.onload = () => {
			const base64String = reader.result as String;
			// console.log(base64String);
			uni.request({
				header: {
					'Authorization': 'Bearer ' + uni.getStorageSync('token')
				},
				url: Server + '/upload/avatar',
				method: 'POST',
				data: {
					'avatar': base64String
				},
				success: (res) => {
					const myResult: MyResult = res.data as MyResult;
					resolve(myResult);
				},
				fail: (err) => {
					console.error(err);
					reject(err);
				}
			});


		}
		// uni.uploadFile({
		// 	url: Server + '/upload/avatar',
		// 	filePath: filePaths[0],
		// 	name: 'file',
		// 	header: {
		// 		'Authorization': 'Bearer ' + uni.getStorageSync('token')
		// 	},
		// 	success: (res) => {
		// 		const myResult : MyResult = JSON.parse(res.data);
        //         uni.showToast({
        //             title: myResult.msg,
        //             duration: 2000
        //         });
        //         resolve(myResult);
		// 	},
		// 	fail: (err) => {
		// 		console.error(err);
		// 		reject(err);
		// 	}
		// })
	})
}