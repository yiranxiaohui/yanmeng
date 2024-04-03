import request from "@/utils/request"

export const getCourseList = () => {
    return request({
        url: '/course/list',
        method: 'GET'
    })
}