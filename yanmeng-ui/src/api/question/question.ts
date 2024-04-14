import request from "@/utils/request"

export const getQuestionList = () => {
    return request({
        url: '/question/list',
        method: 'GET'
    })
}