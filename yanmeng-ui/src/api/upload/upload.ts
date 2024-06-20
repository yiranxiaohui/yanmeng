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