<script setup lang="ts">
import { ref } from 'vue';
import communityList from '@/pages/community/components/community-list.vue'
import articleList from '@/pages/community/components/article-list.vue'
import { onShow } from '@dcloudio/uni-app';
import { getArticleRecommendList } from '@/api/community/article';
import type { CommunityArticle } from '@/api/community/types';

const index = ref(0);

const list = ref([
    { name: '推荐'},
    { name: '社区'}
])

const article = ref([] as CommunityArticle[])

const click = (item: any) => {
    index.value = item.index;
}

onShow(() => {
    if(index.value == 0){
        getArticleRecommendList()
            .then((res) => {
                console.log(res);
                article.value = res as CommunityArticle[];
            })
    }
})

</script>

<template>
    <view class="content">
        <view class="head">
            <up-tabs :list="list" @click="click"></up-tabs>
        </view>
        <article-list v-model="article" v-if="index == 0"></article-list>
        <view class="body" v-else-if="index == 1">
            <community-list></community-list>
        </view>
    </view>
</template>

<style scoped lang="scss">
page{
    height: 100%;
    width: 100%;
}
.content {
    height: 100%;
    display: flex;
    flex-direction: column;
    .head {
        margin-top: var(--status-bar-height);
        display: flex;
        justify-content: center;
        height: 6%;
    }
    .body{
        background-color: whitesmoke;
        display: flex;
        flex-direction: column;
        height: 94%;
        padding-left: 3%;
        padding-right: 3%;
    }
}

</style>