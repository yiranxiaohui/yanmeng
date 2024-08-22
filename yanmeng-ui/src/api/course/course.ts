import request from "@/utils/request"

export const getCourseList = () => {
    return request({
        url: '/course/list',
        method: 'GET'
    })
}

export const getCourseRecommend = () => {
    return request({
        url: '/course/recommend',
        method: 'GET'
    })
}