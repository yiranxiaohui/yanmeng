<script setup lang="ts">
import type { AuthInfo } from '@/api/auth/types';
import { checkLoginStatus, getAuthInfo } from '@/store/user ';
import { onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';

const user = ref({} as AuthInfo)
const loginStatus = ref(false)
const showVersion = ref(false)

const check = () => {
  if(loginStatus.value)
    uni.navigateTo({
      url: '/pages/my/info'
    })
  else
    uni.navigateTo({
        url: '/pages/my/login'
    })
}

onShow(() => {
  loginStatus.value = checkLoginStatus();
  user.value = getAuthInfo();
})

</script>


<template>
    <view class="u-flex u-flex-y-center u-flex-around user-box u-p-t-30 u-p-l-30 u-p-r-20 u-p-b-30" @click="check()">
        <view class="u-m-r-10">
            <u-avatar :size="80" v-if="loginStatus" :src="user.avatar"></u-avatar>
            <u-avatar :size="80" v-else></u-avatar>
        </view>
        <view class="u-flex-1">
            <view class="u-font-24" style="color: white;" v-if="loginStatus">{{ user.nickname }}</view>
            <view class="u-font-24 u-p-b-20" v-else>请先登录</view>
        </view>
        <view class="u-m-l-10 u-p-10">
            <u-icon name="scan" size="28" color="white"></u-icon>
        </view>
        <view class="u-m-l-10 u-p-10">
            <u-icon name="arrow-right" color="white" size="28"></u-icon>
        </view>
    </view>
</template>


<style scoped lang="scss">
.user-box {
    background-image: url('http://120.25.125.227:19000/yanmeng/background/my.jpg');
    background-position: center center;
    background-repeat: no-repeat;
    background-size: cover; /* 让背景图基于容器大小伸缩 */
}
</style>