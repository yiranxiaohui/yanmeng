<script setup lang="ts">
import { checkLoginStatus } from '@/store/user ';

const clear = () => {
	uni.clearStorageSync();
	uni.showToast({
	    icon: 'none',
	    duration: 2000,
	    title: '清除成功',
	})
	checkLoginStatus()
}

</script>

<template>
    <view>
        <u-cell @click="clear()" icon="setting" title="清除缓存"></u-cell>
    </view>
</template>


<style scoped lang="scss">

</style>