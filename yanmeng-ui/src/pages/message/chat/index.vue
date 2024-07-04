<script setup lang="ts">
import { onLoad } from '@dcloudio/uni-app';
import { ref } from 'vue';
const id = ref('');

onLoad((data) => {
    const userId = (data as {id: string}).id;
    id.value = userId;
    // console.log(userId);
})
</script>

<template>
    <view class="content">
        <view>

        </view>
    </view>
</template>

<style>
page {
    height: 100%;
    width: 100%;
}
.content {
    height: 100%;
    width: 100%;
    background-color: whitesmoke;
}
</style>