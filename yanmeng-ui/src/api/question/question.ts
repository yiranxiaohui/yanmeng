import request from "@/utils/request"

// export const getQuestionList = (tagId: string) => {
//     return request({
//         url: '/question/list',
//         method: 'GET',
//         data: {
//             'tagId': tagId
//         }
//     })
// }

export const getQuestionList = (subjectId: string) => {
    return request({
        url: '/question/list',
        method: 'GET',
        data: {
            'subjectId': subjectId
        }
    })
}

export const getQuestionTagList = () => {
    return request({
        url: '/question/tag/list',
        method: 'GET'
    })
}

export const getSubjectList = () => {
    return request({
        url: '/subject/list',
        method: 'GET'
    })
}

export const getSubjectBySubjectId = (subjectId: string) => {
    return request({
        url: '/subject',
        method: 'GET',
        data: {
            'subjectId': subjectId
        }
    })
}