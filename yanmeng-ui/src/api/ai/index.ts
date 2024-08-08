import request from "@/utils/request";
import { Server } from '@/config/server';
import type { SearchImage } from "./types";
import type { LoginResult } from "../auth/types";

// export const sendSearchMessage = async (userInput: string): Promise<ReadableStreamDefaultReader<Uint8Array> | undefined> => {
export const sendSearchMessage = async (userInput: string): Promise<any> => {
	try {
        const response = await fetchDataInChunks(Server + '/ai/search', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({ userInput }),
        });
		return response;
        // if (response.body) {
        //     return response.body.getReader();
        // }
    } catch (error) {
        console.error('Error:', error);
        throw error;
    }
};

// export const sendSearchImage = async (message: SearchImage): Promise<ReadableStreamDefaultReader<Uint8Array> | undefined> => {
export const sendSearchImage = async (message: SearchImage): Promise<any> => {
	try {
		const token : LoginResult = uni.getStorageSync('token');
		let Authorization = ''
		
		if(token.tokenType !== undefined && token.accessToken !== undefined){
		    Authorization = token.tokenType + " " + token.accessToken;
		}
        const response = await fetchDataInChunks(Server + '/ai/image', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
				'Authorization': Authorization
            },
            body: JSON.stringify({ 
				questionUrl: message.questionUrl,
				prompt: message.prompt || '请解答这道题目或者说明这张图片的内容'
			}),
        });
		return response;
        // if (response.body) {
        //     return response.body.getReader();
        // }
    } catch (error) {
        console.error('Error:', error);
        throw error;
    }
};

const fetchDataInChunks = async (url: string, options: any): Promise<any> => {
    return new Promise((resolve, reject) => {
        uni.request({
            url,
            method: options.method,
            header: options.headers,
            data: options.body,
            success: (response) => {
                if (response.statusCode === 200 && response.data) {
                    resolve(response.data);
                } else {
                    reject(new Error('请求失败'));
                }
            },
            fail: (error) => {
                reject(error);
            },
        });
    });
};

export const getSearchMessage = () => {
	return request({
		url: '/ai/getMyChatWithSearch',
		method: 'GET'
	})
}

export const getSearchImage = () => {
	return request({
		url: '/ai/getMyChatWithImage',
		method: 'GET'
	})
}