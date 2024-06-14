<script setup lang="ts">
import { getArticleInfo } from '@/api/community/article';
import type { UserArticle } from '@/api/community/article/types';
import type { Article } from '@/api/community/types';
import { like } from '@/store/article';
import { onLoad, onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';

const articleId = ref('')
const userArticle = ref({
    user: {
        nickname: ''
    },
    article: {
        likeNum: 0
    }
} as UserArticle)

onLoad((options) => {
    const data = options as {articleId: string};
    articleId.value = data.articleId;
})
onShow(() => {
    init()
})
const init = () => {
    getArticleInfo(articleId.value)
    .then((res) => {
        // console.log(res)
        userArticle.value = res as UserArticle;
    })
        
}
const likeArticle = () => {
    like(userArticle.value.article);
}
</script>

<template>
    <view class="content">
        <view class="article">
            <view class="u-p-r-5"><up-avatar :src="userArticle.user.avatar"></up-avatar></view>
            <view class="right">
                <view>
                    <view class="a-head"  >
                        <view class="info">
                            <up-text :text="userArticle.user.nickname"></up-text>
                            <up-text :text="userArticle.article.createTime" size="10"></up-text>
                        </view>
                    </view>
                    <view>
                        <up-text :text="userArticle.article.content"></up-text>
                    </view>
                </view>
                <view class="buttom">
                    <view class="row">
                        <u-icon name="thumb-up" size="28" @click="likeArticle()"></u-icon>
                        <up-text :text="userArticle.article.likeNum"></up-text>
                    </view>
                    
                    <u-icon name="chat" size="28"></u-icon>
                    <u-icon name="share-square" size="28"></u-icon>
                </view>
            </view>
        </view>
        <view class="common">
            <view>
                <up-text text="评论"></up-text>
            </view>
        </view>
    </view>
</template>

<style scoped lang="scss">
#page {
    height: 100%;
    width: 100%;
}
.content {
    height: 100%;
    width: 100%;
    background-color: whitesmoke;
    .article{
        display: flex;
        flex-direction: row;
        padding: 10px;
        background-color: white;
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
    .common {
        margin-top: 5%;
        background-color: white;
        padding: 5%;
    }
}
</style>