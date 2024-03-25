import { Server } from "@/config/server";
import type { MyResult } from "@/types/request";
import request from "@/utils/request";

export const getStudyRoomList = () => {
	return request({
		url: '/st/list',
		method: 'GET',
	})
}

export const getStudyRoom = (stId : number) => {
	return request({
	    url: '/st',
		method: 'GET',
		data: {
		    'stId': stId
		}
	})
}