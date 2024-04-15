import request from "@/utils/request"

export const searchSchoolByKeyword = (keyword: string) => {
    return request({
        url: '/school/search',
        method: 'GET',
        data: {
            'keyword': keyword
        }
    })
}

export const getSchoolList = () => {
    return request({
        url: '/school/list',
        method: 'GET',
    })
}

