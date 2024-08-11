<script setup lang="ts">
import { ref } from 'vue';
import yList from '@/pages/community/components/y-list.vue'


const list = ref([
    { name: '推荐'},
    { name: '社区'}
])

</script>

<template>
    <view class="content">
        <view class="head">
            <up-tabs :list="list" @click="click"></up-tabs>
        </view>
        <y-list class="body"></y-list>
    </view>
</template>

<style scoped lang="scss">
page{
    height: 100%;
    width: 100%;
}
.content {
    height: 100%;
    .head {
        display: flex;
        justify-content: center;
        height: 5%;
    }
    .body{
        background-color: whitesmoke;
        display: flex;
        flex-direction: column;
        padding: 3%;
        height: 90%;
    }
}

</style>