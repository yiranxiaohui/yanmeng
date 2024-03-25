import request from "@/utils/request";

export const getLatelyReservation = () => {
	return request({
		url: '/seat/lately',
		method: 'GET',
	})
}