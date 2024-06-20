import type { Article, Community } from "@/api/community/types";
import request from "@/utils/request";

export const getCommunityList = () : Promise<any> => {
    return request({
		url: '/community/list',
		method: 'GET'
	})
}

export const getAllCommunity = () : Promise<any> => {
    return request({
		url: '/community/all',
		method: 'GET'
	})
}

export const getCommunityInfo = (communityId: String) => {
	return request({
		url: '/community/info',
		method: 'GET',
		data: {
		    'communityId': communityId
		}
	})
}

export const getCommunityLabelList = (communityId : String) => {
	return request({
		url: '/community/label/list',
		method: 'GET',
		data: {
			'communityId': communityId
		}
	})
}

export const getCommunityArticleList = (communityId : String, labelId : String) => {
    return request({
        url: '/community/article/list',
		method: 'GET',
		data: {
			'communityId': communityId,
		    'labelId': labelId
		}
    })
}

export const getArticleInfo = (articleId : String) => {
	return request({
		url: '/community/article/info',
		method: 'GET',
		data: {
			'articleId': articleId
		}
	})
}

export const publishArticle = (communityId: String, labelId : String, article: Article) => {
	return request({
		url: '/community/article/edit',
		method: 'POST',
		data: {
			'communityId': communityId,
			'labelId': labelId,
			'article': article
		},
	});
}

export const addCommunity = (community : Community) => {
	return request({
		url: '/community/add',
		method: 'POST',
		data: {
			name: community.name
		}
	})
}

export const articleLike = (articleId : string) => {
	return request({
		url: '/article/like/'+articleId,
		method: 'POST',
	})
}