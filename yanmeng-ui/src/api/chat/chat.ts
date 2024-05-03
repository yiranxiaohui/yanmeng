import request from "@/utils/request";

export const sendMessage = (question: string) => {
	return request({
		url: '/chat/quiz',
		method: 'GET',
		data: {
			q: question
		}
	})
}