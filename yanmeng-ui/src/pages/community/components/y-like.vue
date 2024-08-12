<script setup lang="ts">
import { articleLike } from '@/api/community';
import type { Article } from '@/api/community/article/types';

const article = defineModel({
    default: {} as Article
})

const like = (article: Article) => {
    articleLike(article.id).then(() => {
        article.likeNum += 1;
        article.isLike = true;
    })
}
</script>

<template>
  <view class="liked" v-if="article.isLike">
    <u-icon color="#1296db" name="thumb-up-fill" size="28" @click="like(article)"></u-icon>
    <up-text color="#1296db" :text="article.likeNum"></up-text>
  </view>
    <view class="like" v-else>
        <u-icon name="thumb-up" size="28" @click="like(article)"></u-icon>
        <up-text :text="article.likeNum"></up-text>
    </view>
</template>

<style scoped lang="scss">
.liked, .like{
    display: flex;
    background-color: white;
}
</style>