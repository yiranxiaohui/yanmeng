<script setup lang="ts">
import { getArticleRecommendList } from '@/api/community/article';
import type { CommunityArticle } from '@/api/community/types';
import { onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';
import yLike from '@/pages/community/components/y-like.vue'
import { getCommunityArticleList } from '@/api/community';

const articleList = ref([] as CommunityArticle[])

const props = defineProps({
    isRecommend: {
        type: Boolean,
        default: false
    }
})

onShow(() => {
    if(props.isRecommend) {
        getArticleRecommendList()
            .then((res) => {
                console.log(res);
                articleList.value = res as CommunityArticle[];
            })
    }
})

const toArticleInfo = (article: CommunityArticle) => {
    uni.navigateTo({
        url: '/pages/community/article/info/index?articleId=' + article.article.id
    })
}

const getArticle = (communityId: string, labelId: string) => {
    getCommunityArticleList(communityId, labelId)
        .then((data) => {
            articleList.value = data as CommunityArticle[];
        })
}

defineExpose({
    getArticle
})
</script>

<template>
    <view class="content-article">
        <view v-for="(item, index) in articleList">
            <view class="article">
                <view class="u-p-r-5"><up-avatar :src="item.user.avatar"></up-avatar></view>
                <view class="right">
                    <view @click="toArticleInfo(item)">
                        <view class="a-head"  >
                            <view class="info">
                                <up-text :text="item.user.nickname"></up-text>
                                <uni-dateformat :date="item.article.createTime" style="font-size: 10px;"></uni-dateformat>
                            </view>
                            <u-icon class="icon" name="arrow-down"></u-icon>
                        </view>
                        <view class="content">
                            <up-text :text="item.article.content"></up-text>
                        </view>
                    </view>
                    <view class="buttom">
                        <y-like v-model="item.article"></y-like>
                        <u-icon @click="toArticleInfo(item)" name="chat" size="28"></u-icon>
                        <u-icon name="share-square" size="28"></u-icon>
                    </view>
                </view>
            </view>
        </view>
    </view>
</template>

<style scoped lang="scss">
.content-article {
    height: 100%;
    background-color: whitesmoke;
    // height: 750px;
    overflow-y: auto; /* 根据需要显示垂直滚动条 */
    .article{
        display: flex;
        flex-direction: row;
        margin: 3%;
        border-radius: 15px;
        padding: 3%;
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
            }
        }
    }
}
</style>