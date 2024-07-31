import request from "@/utils/request"

export const getUserInfoById = (userId: string) => {
    return request({
        url: '/user/info/id',
        method: 'GET',
        data: {
            userId: userId
        }
    })
}

export const searchUser = (keyword : String) => {
    return request({
        url: '/user/search',
        method: 'GET',
        data: {
            keyword: keyword
        }
    })
}

export const followUser = (followee : String) => {
    return request({
        url: '/user/follow/' + followee,
        method: 'POST'
    })
}