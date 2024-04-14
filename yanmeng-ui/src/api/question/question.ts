import request from "@/utils/request"

export const getQuestionList = () => {
    return request({
        url: '/question/list',
        method: 'GET'
    })
}

export const getQuestionTagList = () => {
    return request({
        url: '/question/tag/list',
        method: 'GET'
    })
}