import { Server } from "@/config/server";
import type { Article, Community } from "@/types/data";
import type { MyResult } from "@/types/request";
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

export const getArticleInfo = (articleId : number) : Promise<any> => {
    return new Promise((resolve, reject) => {
        uni.request({
            header: {
				'Authorization': 'Bearer ' + uni.getStorageSync('token')
			},
			url: Server + '/community/article/info',
			method: 'GET',
			data: {
				'articleId': articleId
			},
			success: (res) => {
                const myResult: MyResult = res.data as MyResult;
                resolve(myResult);
			},
			fail: (err) => {
				console.error(err);
				reject(err);
			}
        });
    })
}

export const publishArticle = (community: Community, article: Article): Promise<any> => {
    return new Promise((resolve, reject) => {
		uni.request({
			header: {
				'Authorization': 'Bearer ' + uni.getStorageSync('token'),
			},
			url: Server + '/community/article/edit',
			method: 'POST',
			data: {
				'community': community,
				'article': article
			},
			success: (res) => {
				const myResult: MyResult = res.data as MyResult;
				resolve(myResult);
			},
			fail: (err) => {
				console.error(err);
				reject(err);
			}
		})
	})
}