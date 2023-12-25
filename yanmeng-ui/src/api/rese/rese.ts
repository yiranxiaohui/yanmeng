import { Server } from "@/config/server";
import type { MyResult } from "@/types/request";

export const getLatelyReservation = (): Promise<any> => {
	return new Promise((resolve, reject) => {
		uni.request({
			header: {
				'Authorization': 'Bearer ' + uni.getStorageSync('token')
			},
			url: Server + '/seat/lately',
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