<script setup lang="ts">
import { articleLike } from '@/api/community';
import type { Article } from '@/api/community/article/types';

const article = defineModel({
    default: {} as Article
})

const like = (article: Article) => {
    articleLike(article.id).then(() => {
        article.likeNum += 1;
    })
}
</script>

<template>
    <view class="like">
        <u-icon name="thumb-up" size="28" @click="like(article)"></u-icon>
        <up-text :text="article.likeNum"></up-text>
    </view>
</template>

<style scoped lang="scss">
.like {
    display: flex;
    background-color: white;
}
</style>