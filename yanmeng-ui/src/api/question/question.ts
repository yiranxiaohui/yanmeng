import request from "@/utils/request"

export const getQuestionList = (tagId: string) => {
    return request({
        url: '/question/list',
        method: 'GET',
        data: {
            'tagId': tagId
        }
    })
}

export const getQuestionTagList = () => {
    return request({
        url: '/question/tag/list',
        method: 'GET'
    })
}