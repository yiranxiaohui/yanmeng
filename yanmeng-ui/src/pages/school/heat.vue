<script setup lang="ts">
import { ref } from 'vue';

const src = ref("http://120.25.125.227:19000/yanmeng/热力图.png")
</script>

<template>
    <view class="content" >
        <scroll-view :scroll-x="true">
            <up-image width="892" height="655" :src="src"></up-image>
        </scroll-view>
    </view>
</template>

<style scoped lang="scss">
.content {
    // scroll
    display: flex;
    align-items: center;
    justify-content: center;
}
</style>