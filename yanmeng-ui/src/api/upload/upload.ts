import type { LoginResult } from "../auth/types";
import { Server } from "@/config/server";

export const uploadAvatar = (filePath : string) => {
	const token : LoginResult = uni.getStorageSync('token');
	let options : UniNamespace.RequestOptions = {
		url: Server + '/upload/avatar',
		header: {
			Authorization: ''
		}
	};
	if(token.tokenType !== undefined && token.accessToken !== undefined){
		// options.header
	    options.header["Authorization"] = token.tokenType + " " + token.accessToken;
	}
	uni.uploadFile({
		url: options.url,
		filePath: filePath,
		name: 'avatar',
		header: options.header,
		success: (uploadFileRes) => {
			console.log(uploadFileRes.data);
		}
	})
}

export const uploadImage = (filePath : string) => {
    return new Promise((resolve, reject) => {
        const token : LoginResult = uni.getStorageSync('token');
        let headers = {
            Authorization: ''
        };
        if(token.tokenType !== undefined && token.accessToken !== undefined){
            headers["Authorization"] = token.tokenType + " " + token.accessToken;
        }
        uni.uploadFile({
            url: Server + '/upload/image',
            filePath: filePath,
            name: 'image',
            header: headers,
            success: (uploadFileRes) => {
                try {
                    const responseData = JSON.parse(uploadFileRes.data);
                    const imageUrl: string = responseData.data;
                    resolve(imageUrl);
                } catch (e) {
                    console.error('解析响应数据时出错:', e);
                    reject(e);
                }
            },
            fail: (err) => {
                console.error('上传失败', err);
                reject(err);
            }
        });
    });
}
