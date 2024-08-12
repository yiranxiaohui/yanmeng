<script setup lang="ts">
import { onLoad, onShow } from '@dcloudio/uni-app';
import type { Community, CommunityArticle, Label } from '@/api/community/types';
import { ref } from 'vue';
import { getCommunityArticleList, getCommunityLabelList } from '@/api/community';
import articleList from '@/pages/community/components/article-list.vue'

const searchValue = ref('');
const labelData = ref([] as Label[]);
const communityId = ref('');
const article = ref([] as CommunityArticle[]);

onLoad((option) =>{
    let communityData = option as Community;
    communityId.value = communityData.id;
})
onShow(() => {
    getCommunityLabelList(communityId.value)
        .then((data) => {
            if(data == null) return;
            labelData.value = data as Label[];
            console.log(labelData.value);
            if(labelData.value?.length > 0){
                getArticle(communityId.value, labelData.value[0].id);
            }
        })
})
const back = () => {
    uni.navigateBack();
}

const selectLabelChange = (item: any) => {
    getArticle(communityId.value, item.id);
}

const getArticle = (communityId: string, articleId: string) => {
    getCommunityArticleList(communityId, articleId)
        .then((data) => {
            article.value = data as CommunityArticle[];
        })
}

const editNavTo = () => {
    uni.navigateTo({
        url: '/pages/community/edit?communityId=' + communityId.value
    })
}
</script>

<template>
    <view class="body">
        <view class="head">
            <view class="row">
                <u-icon name="arrow-left" size="28" @click="back()"></u-icon>
                <up-search placeholder="请输入你输入的内容" v-model="searchValue" :showAction="false"></up-search>
                <u-icon name="list" size="28"></u-icon>
            </view>
        </view>
        <view class="tabs">
            <up-tabs :list="labelData" @click="selectLabelChange"></up-tabs>
        </view>
        <article-list v-model="article"></article-list>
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
    background-color: whitesmoke;
    .head{
        margin-top: var(--status-bar-height);
        .row {
            display: flex;
            flex-direction: row;
            align-items: center;
            justify-content: center;
            padding: 3%;
        }
    }
    .tabs {
        border-radius: 15px;
        margin-left: 3%;
        margin-right: 3%;
        background-color: white;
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
</style>