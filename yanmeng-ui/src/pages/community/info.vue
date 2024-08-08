<script setup lang="ts">
import { getArticleInfo } from '@/api/community/article';
import type { UserArticle } from '@/api/community/article/types';
import { like } from '@/store/article';
import { onLoad, onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';
import yLike from '@/pages/community/components/y-like.vue'
import yFollow from '@/pages/community/components/y-follow.vue'

const articleId = ref('')
const userArticle = ref({
    user: {
        nickname: ''
    },
    article: {
        likeNum: 0
    }
} as UserArticle)
const common = ref('')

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
            <view class="head">
                <view class="u-p-r-5"><up-avatar :src="userArticle.user.avatar"></up-avatar></view>
                <view class="right">
                    <view>
                        <view class="a-head"  >
                            <view class="info">
                                <up-text :text="userArticle.user.nickname"></up-text>
                                <!-- <up-text :text="userArticle.article.createTime" size="10"></up-text> -->
								<uni-dateformat :date="userArticle.article.createTime" style="font-size: 10px;"></uni-dateformat>
                            </view>
                            <y-follow style="width: 20%;"></y-follow>
                        </view>
                        <view>
                            <up-text :text="userArticle.article.content"></up-text>
                        </view>
                    </view>
                    <view class="buttom">
                        <y-like v-model="userArticle.article"></y-like>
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
        
        <view class="footer">
            <up-input class="input" v-model="common" placeholder="请输入内容"></up-input>
            <up-icon class="icon" name="mic" size="28"></up-icon>
            <up-icon class="icon" name="photo" size="28"></up-icon>
            <up-icon class="icon" name="star" size="28"></up-icon>
            <up-icon class="icon" name="share" size="28"></up-icon>
        </view>
    </view>
</template>

<style scoped lang="scss">
page {
    height: 100%;
    width: 100%;
}
.content {
    height: 100%;
    width: 100%;
    display: flex;
    flex-direction: column;
    background-color: whitesmoke;
    .article {
        flex: 1;
        .head{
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
                    justify-content: space-between;
                }
            }
        }
        .common {
            margin-top: 5%;
            background-color: white;
            padding: 5%;
        }
    }

    .footer {
        position: fixed;
        bottom: 0;
        background-color: white;
        display: flex;
        width: 100%;
        .input {
            border-radius: 20px;
            background-color: whitesmoke;
        }
        .icon {
            padding-left: 2%;
            padding-right: 2%;
        }
    }
}
</style>