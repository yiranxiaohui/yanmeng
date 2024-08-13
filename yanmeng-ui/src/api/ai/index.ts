import request from "@/utils/request";
import { Server } from '@/config/server';
import type { SearchImage } from "./types";
import type { LoginResult } from "../auth/types";

//params: {q: string} /chat/quiz/search POST
export const sendSearchMessage = ((userInput: string) => {
    return request({
        url: '/chat/quiz/search?q=' + userInput,
        method: 'POST',
    })
})

export const sendSearchImage = ((message: SearchImage) => {
    return request({
        url: '/chat/quiz/image',
        method: 'POST',
        data: message
    })
})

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