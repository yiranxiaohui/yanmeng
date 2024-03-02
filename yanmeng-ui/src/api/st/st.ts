import { Server } from "@/config/server";
import type { MyResult } from "@/types/request";

export const getStudyRoomList = () : Promise<any> => {
    return new Promise((resolve, reject) => {
        uni.request({
            header: {
				'Authorization': 'Bearer ' + uni.getStorageSync('token')
			},
			url: Server + '/st/list',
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

export const getStudyRoom = (stId : number) : Promise<any> => {
    return new Promise((resolve, reject) => {
        uni.request({
            header: {
				'Authorization': 'Bearer ' + uni.getStorageSync('token')
			},
			url: Server + '/st',
			data: {
				'stId': stId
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