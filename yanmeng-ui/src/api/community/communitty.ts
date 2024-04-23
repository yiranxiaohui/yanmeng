import type { Article, Community } from "@/api/community/types";
import request from "@/utils/request";

export const getCommunityList = () : Promise<any> => {
    return request({
		url: '/community/list',
		method: 'GET'
	})
}

export const getCommunityInfo = (communityId: number) => {
	return request({
		url: '/community/info',
		method: 'GET',
		data: {
		    'communityId': communityId
		}
	})
}

export const getCommunityLabelList = (communityId : number) => {
	return request({
		url: '/community/label/list',
		method: 'GET',
		data: {
			'communityId': communityId
		}
	})
}

export const getCommunityArticleList = (labelId : number) => {
    return request({
        url: '/community/article/list',
		method: 'GET',
		data: {
		    'labelId': labelId
		}
    })
}

export const getArticleInfo = (articleId : number) => {
	return request({
		url: '/community/article/info',
		method: 'GET',
		data: {
			'articleId': articleId
		}
	})
}

export const publishArticle = (community: Community, article: Article) => {
	return request({
		url: '/community/article/edit',
		method: 'POST',
		data: {
			'community': community,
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