<script setup lang="ts">
import { onLoad, onShow } from '@dcloudio/uni-app';
import type { Article, Community, CommunityArticle, Label } from '@/api/community/types';
import { ref } from 'vue';
import { articleLike, getCommunityArticleList, getCommunityLabelList } from '@/api/community';

const searchValue = ref('');
const labelData = ref([] as Label[]);
const articleList = ref([] as CommunityArticle[]);
const communityId = ref('');

onLoad((option) =>{
    let communityData = option as Community;
    communityId.value = communityData.id;
})
onShow(() => {
    getCommunityLabelList(communityId.value)
        .then((data) => {
            labelData.value = data as Label[];
            if(labelData.value.length > 0){
                getArticle(communityId.value, labelData.value[0].id)
            }
        })
})
const back = () => {
    uni.navigateBack();
}

const getArticle = (communityId: string, labelId: string) => {
    getCommunityArticleList(communityId, labelId)
    .then((data) => {
        articleList.value = data as CommunityArticle[];
    })
}
const selectLabelChange = (item: any) => {
    getArticle(communityId.value, item.id);
}
const editNavTo = () => {
    uni.navigateTo({
        url: '/pages/community/edit?communityId=' + communityId.value
    })
}
const like = (article: Article) => {
    article.likeNum += 1;
    articleLike(article.id);
}
const toArticleInfo = (article: CommunityArticle) => {
    uni.navigateTo({
        url: '/pages/community/info?articleId=' + article.article.id
    })
}
</script>

<template>
    <view class="body">
        <view class="head">
            <up-row class="u-p-t-20 u-p-b-20">
                <up-col span="1">
                    <u-icon name="arrow-left" size="28" @click="back()"></u-icon>
                </up-col>
                <up-col span="10">
                    <u-search placeholder="请输入你输入的内容" v-model="searchValue" :showAction="false"></u-search>
                </up-col>
                <up-col span="1">
                    <u-icon name="list" size="28"></u-icon>
                </up-col>
            </up-row>
        </view>
        <view>
            <up-tabs :list="labelData" @click="selectLabelChange"></up-tabs>
        </view>
        <view class="list-view">
            <view v-for="(item, index) in articleList">
                <view class="article">
                    <view class="u-p-r-5"><up-avatar :src="item.user.avatar"></up-avatar></view>
                    <view class="right">
                        <view @click="toArticleInfo(item)">
                            <view class="a-head"  >
                                <view class="info">
                                    <up-text :text="item.user.nickname"></up-text>
                                    <up-text :text="item.article.createTime" size="10"></up-text>
                                </view>
                                <u-icon class="icon" name="arrow-down"></u-icon>
                            </view>
                            <view class="content">
                                <up-text :text="item.article.content"></up-text>
                            </view>
                        </view>
                        <view class="buttom">
                            <view class="row">
                                <u-icon name="thumb-up" size="28" @click="like(item.article)"></u-icon>
                                <up-text :text="item.article.likeNum"></up-text>
                            </view>
                            
                            <u-icon name="chat" size="28"></u-icon>
                            <u-icon name="share-square" size="28"></u-icon>
                        </view>
                    </view>
                </view>
            </view>
        </view>
        <u-icon class="fixed-button" @click="editNavTo()" name="edit-pen-fill" size="32" color="#ffffff"></u-icon>
    </view>
</template>

<style scoped lang="scss">
page{
    height: 100%;
}
.body{
    display: flex;
    flex-direction: column;
    height: 100%;
    .head{
        margin-top: var(--status-bar-height);
        background-color: #fafafa;
        height: 60px;
    }
    .list-view{
        height: 750px;
        overflow-y: auto; /* 根据需要显示垂直滚动条 */
        .article{
            display: flex;
            flex-direction: row;
            padding: 10px;
            .right{
                display: flex;
                flex-direction: column;
                flex-grow: 9;
                .a-head{
                    display: flex;
                    flex-direction: row;
                    flex-basis: 100%;
                    .info{
                        display: flex;
                        flex-direction: column;
                        flex-grow:9
                    }
                    .icon{
                        justify-content: center;
                        flex-grow: 1;
                    }
                }
                .buttom{
                    padding: 5px;
                    display: flex;
                    flex-direction: row;
                    justify-content: space-between;
                    .row {
                        display: flex;
                    }
                }
            }
        }
    }
    .fixed-button {
        position: fixed; /* 固定定位 */
        bottom: 40px; /* 距离底部的距离 */
        right: 20px; /* 距离右侧的距离 */
        width: 70px;
        height: 70px;
        border-radius: 50%;
        justify-content: center;
        align-items: center;
        background-color: #3cb5b5fe;
    }
    
}
</style>@/api/community/community