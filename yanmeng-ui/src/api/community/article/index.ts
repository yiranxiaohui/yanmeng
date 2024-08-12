import request from "@/utils/request"

export const getArticleInfo = (articleId: string) => {
    return request({
        url: '/article/info',
        method: 'GET',
        data: {
            articleId: articleId
        }
    })
}

export const getArticleRecommendList = () => {
    return request({
        url: '/article/recommend/list',
        method: 'GET',
    })
}