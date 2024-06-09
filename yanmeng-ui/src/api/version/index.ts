import request from "@/utils/request"

export const check = (currentVersion: string) => {
	return request({
		url: '/version/check',
		method: 'GET',
        data: {
            currentVersion: currentVersion
        }
	})
}