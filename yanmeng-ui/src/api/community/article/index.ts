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

export const getArticleReview = (articleId: string) => {
    return request({
        url: '/article/review/list',
        method: 'GET',
        data: {
            articleId: articleId
        }
    })
}

// post /article/review/publish
export const postArticleReview = (articleId: string, content: string) => {
    return request({
        url: '/article/review/publish',
        method: 'POST',
        data: {
            article: {
                id: articleId
            },
            review: {
                content: content
            }
        }
    })
}

export const getArticleRecommendList = () => {
    return request({
        url: '/article/recommend/list',
        method: 'GET',
    })
}

export const getArticleList = () => {
    return request({
        url: '/article/list',
        method: 'GET',
    })
}