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

export const getGraduateSchoolList = (page : number, size: number, keyword: string) => {
    return request({
        url: '/school/graduate/list',
        method: 'GET',
        data: {
            'page': page,
            'size': size,
            'keyword': keyword
        }
    })
}

export const getSchoolInfo = (id : number) => {
    return request({
        url: '/school/info',
        method: 'GET',
        data: {
            'id': id
        }
    })
}

