<script setup lang="ts">
import { ref } from 'vue';
import communityList from '@/pages/community/components/community-list.vue'
import articleList from '@/pages/community/components/article-list.vue'

const index = ref(0);

const list = ref([
    { name: '推荐'},
    { name: '社区'}
])

const click = (item: any) => {
    index.value = item.index;
}

</script>

<template>
    <view class="content">
        <view class="head">
            <up-tabs :list="list" @click="click"></up-tabs>
        </view>
        <article-list v-if="index == 0" :is-recommend="true"></article-list>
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