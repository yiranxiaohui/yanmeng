<script setup lang="ts">
import { onLoad } from '@dcloudio/uni-app';
import { ref } from 'vue';
const sessionId = ref('');

onLoad((data) => {
    sessionId.value = (data as {sessionId: string}).sessionId;
    console.log(sessionId.value);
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
    background-color: whitesmoke;
}
.content {
    height: 100%;
    width: 100%;

}
</style>