<script setup lang="ts">
import { getArticleInfo, getCommunityInfo, publishArticle } from '@/api/community';
import type { Article, Community } from '@/api/community/types';
import { onLoad } from '@dcloudio/uni-app';
import { ref } from 'vue';

const article = ref({} as Article);
const community = ref({
    name: ''
} as Community);

onLoad((option) => {
    let Data = option as { 'articleId': number, 'communityId': number};
    community.value.id = Data.communityId;
    getCommunityInfo(Data.communityId)
        .then((data) => {
            community.value = data as Community;
            // console.log(data);
        })
    if(Data.articleId != -1){
        // 获取文章详情
        getArticleInfo(Data.articleId)
            .then((res) => {
                // console.log(res);
            })
    }
})

const publish = () => {
    // 发布文章
    article.value.content = inputValue.value;
    publishArticle(community.value, article.value)
        .then((res) => {
            back()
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
            <up-text class="cancal" align="center" text="取消" @click="back();"></up-text>
            <up-text class="name" align="center" :text="community.name"></up-text>
            <up-text class="release" @click="publish()" align="center" text="发布"></up-text>
        </view>
        <up-line></up-line>
        <view class="input">
            <up-textarea
                class="input"
                v-model="inputValue"
                placeholder="请输入内容"
                border="none"
                height="600"
                maxlength="1000"
				:adjustPosition="false"
                count >
            </up-textarea>
        </view>
    </view>
</template>

<style lang="scss" scoped>
#page {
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
</style>@/api/community/community@/api/community