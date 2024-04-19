import request from "@/utils/request";

export const getUserInfo = async () => {
	return await request({
		url: '/user/info',
		method: 'GET',
	})
}

export const setUserSchoolBySchoolId = (schoolId: string) => {
    return request({
        url: '/user/school',
        method: 'PUT',
		data: {
			'schoolId': schoolId
		}
    })
}

export const setUserSex = (sex: string) => {
	return request({
		url: '/user/sex',
		method: 'PUT',
		data: {
			'sex': sex
		}
	})
}

export const setNickname = (nickname: string) => {
	return request({
		url: '/user/nickname',
		method: 'PUT',
		data: {
			'nickname': nickname
		}
	})
}

export const setPhone = (phone: string) => {
	return request({
		url: '/user/phone',
		method: 'PUT',
		data: {
			'phone': phone
		}
	})
}