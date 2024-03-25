<script setup lang="ts">
import { getArticleInfo, getCommunityInfo, publishArticle } from '@/api/community/communitty';
import type { Article, Community } from '@/types/data';
import { onLoad } from '@dcloudio/uni-app';
import { ref } from 'vue';

const article = ref({} as Article);
const community = ref({} as Community);

onLoad((option) => {
    let Data = option as { 'articleId': number, 'communityId': number};
    // console.log(Data.articleId, Data.communityId);
    community.value.communityId = Data.communityId;
    getCommunityInfo(Data.communityId)
        .then((data) => {
            community.value = data as Community;
        })

    if(Data.articleId != -1){
        // 获取文章详情
        getArticleInfo(Data.articleId)
            .then((res) => {
                console.log(res);
            })
    };
})

const publish = () => {
    // 发布文章
    article.value.content = inputValue.value;
    publishArticle(community.value, article.value)
        .then((res) => {
            console.log(res);
        })
}

const inputValue = ref('');

const back = () => {
    console.log(article.value);
    uni.navigateBack();
}

</script>

<template>
    <view class="body">
        <view class="head">
            <u-text class="cancal" align="center" text="取消" @click="back();"></u-text>
            <u-text class="name" align="center" :text="community.name"></u-text>
            <u-text class="release" @click="publish()" align="center" text="发布"></u-text>
        </view>
        <u-line></u-line>
        <view class="input">
            <u-textarea 
                class="input"
                v-model="inputValue"
                placeholder="请输入内容"
                border="none"
                height="600"
                maxlength="1000"
                count >
            </u-textarea>
        </view>
    </view>
</template>

<style lang="scss" scoped>
page{
    height: 100%;
}
.body{
    display: flex;
    flex-direction: column;
    height: 100%;
    .head{
        display: flex;
        flex-direction: row;
        margin-top: 9%;
        height: 60px;
        margin-left: 10px;
        margin-right: 10px;
        .cancal{
            flex-grow: 1;
        }
        .name{
            flex-grow: 8;
        }
        .release{
            flex-grow: 1;
        }
    }
    .input{
        height:80%;
    }
}
</style>