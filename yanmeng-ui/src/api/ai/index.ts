import request from "@/utils/request";
import { Server } from '@/config/server';
import type { SearchImage } from "./types"
import type { LoginResult } from "../auth/types";

export const sendSearchMessage = async (userInput: string): Promise<ReadableStreamDefaultReader<Uint8Array> | undefined> => {
    try {
        const response = await fetch(Server + '/ai/search', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({ userInput }),
        });

        if (response.body) {
            return response.body.getReader();
        }
    } catch (error) {
        console.error('Error:', error);
        throw error;
    }
};

export const sendSearchImage = async (message: SearchImage): Promise<ReadableStreamDefaultReader<Uint8Array> | undefined> => {
    try {
		const token : LoginResult = uni.getStorageSync('token');
		let Authorization = ''
		
		if(token.tokenType !== undefined && token.accessToken !== undefined){
		    Authorization = token.tokenType + " " + token.accessToken;
		}
        const response = await fetch(Server + '/ai/image', {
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

        if (response.body) {
            return response.body.getReader();
        }
    } catch (error) {
        console.error('Error:', error);
        throw error;
    }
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