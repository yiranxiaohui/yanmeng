import request from "@/utils/request"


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