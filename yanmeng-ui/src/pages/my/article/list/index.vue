<script setup lang="ts">
import { getArticleList, getArticleRecommendList } from '@/api/community/article';
import type { CommunityArticle } from '@/api/community/types';
import articleList from '@/pages/community/components/article-list.vue'
import { onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';

const article = ref([] as CommunityArticle[])

onShow(() => {
    getArticleList()
        .then((res) => {
            console.log(res);
            article.value = res as CommunityArticle[];
        })
})

</script>

<template>
    <article-list v-model="article"></article-list>
</template>

<script setup lang="scss">

</script>