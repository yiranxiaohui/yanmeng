<script setup lang="ts">
import { ref } from 'vue';

const src = ref("http://yanmeng.huinao.top:19000/yanmeng/热力图.png")
</script>

<template>
    <view class="content">
        <!-- <cover-view :src="src"></cover-view> -->
        <up-image width="800" height="800" :src="src"></up-image>
    </view>
</template>

<style scoped lang="scss">
.content {
    display: flex;
    align-items: center;
    justify-content: center;
}
</style>