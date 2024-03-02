import { Server } from "@/config/server";
import type { Article, Community } from "@/types/data";
import type { MyResult } from "@/types/request";

export const getCommunityList = () : Promise<any> => {
    return new Promise((resolve, reject) => {
        uni.request({
            header: {
				'Authorization': 'Bearer ' + uni.getStorageSync('token')
			},
			url: Server + '/community/list',
			method: 'GET',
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

export const getCommunityInfo = (communityId: number) : Promise<any> => {
    return new Promise((resolve, reject) => {
        uni.request({
            header: {
				'Authorization': 'Bearer ' + uni.getStorageSync('token')
			},
			url: Server + '/community/info',
			data: {
				'communityId': communityId
			},
			method: 'GET',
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

export const getCommunityLabelList = (communityId : number) : Promise<any> => {
    return new Promise((resolve, reject) => {
        uni.request({
            header: {
				'Authorization': 'Bearer ' + uni.getStorageSync('token')
			},
			url: Server + '/community/label/list',
			method: 'GET',
			data: {
				'communityId': communityId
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

export const getCommunityArticleList = (labelId : number) : Promise<any> => {
    return new Promise((resolve, reject) => {
        uni.request({
            header: {
				'Authorization': 'Bearer ' + uni.getStorageSync('token')
			},
			url: Server + '/community/article/list',
			method: 'GET',
			data: {
				'labelId': labelId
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