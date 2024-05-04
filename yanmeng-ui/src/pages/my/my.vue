<script setup lang="ts">
import {ref} from "vue";
import { onShow } from "@dcloudio/uni-app";
import type { AuthInfo } from "@/api/auth/types";

const user = ref({} as AuthInfo)
const loginStatus = ref(false)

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
const clear = () => {
	uni.clearStorageSync();
	uni.showToast({
	    icon: 'none',
	    duration: 2000,
	    title: '清除成功',
	})
}
onShow(() => {
  // console.log("my页面加载-->")
  user.value = uni.getStorageSync('authInfo')
  // console.log(user)
  if(Object.keys(user).length == 0){
    loginStatus.value = false
    // console.log("未登录")
  }else{
    loginStatus.value = true
    // console.log("已登录")
  }
})
</script>

<template>
  <view class="content">
    <view class="u-flex u-flex-y-center u-flex-around user-box u-p-t-30 u-p-l-30 u-p-r-20 u-p-b-30" @click="check()">
      <view class="u-m-r-10">
        <u-avatar :size="80" v-if="loginStatus" :src="user.avatar"></u-avatar>
        <u-avatar :size="80" v-else></u-avatar>
      </view>
      <view class="u-flex-1">
        <view class="u-font-24 u-p-b-20" v-if="loginStatus">{{ user.nickname }}</view>
        <view class="u-font-24 u-p-b-20" v-else>请先登录</view>
      </view>
      <view class="u-m-l-10 u-p-10">
        <u-icon name="scan" color="#969799" size="28"></u-icon>
      </view>
      <view class="u-m-l-10 u-p-10">
        <u-icon name="arrow-right" color="#969799" size="28"></u-icon>
      </view>
    </view>
	<view class="body">
		<view class="u-m-t-20">
		  <u-cell-group>
		    <u-cell icon="rmb-circle" title="课程"></u-cell>
		  </u-cell-group>
		</view>
		
		<view class="u-m-t-20">
		  <u-cell-group>
		    <u-cell icon="star" title="书架"></u-cell>
		    <u-cell icon="photo" title="云盘"></u-cell>
		    <u-cell icon="coupon" title="小组"></u-cell>
		    <u-cell icon="heart" title="笔记本"></u-cell>
		  </u-cell-group>
		</view>
		
		<view class="u-m-t-20">
		  <u-cell-group>
		    <u-cell icon="setting" title="设置"></u-cell>
			<u-cell @click="clear()" icon="setting" title="清楚缓存"></u-cell>
		  </u-cell-group>
		</view>
	</view>
  </view>
</template>

<style lang="scss" scoped>
// page{
//   background-color: #ededed;
// }
.content {
	background-color: #ededed;
	height: 100%;
	.user-box{
		background-color: #f8f8f8;
	}
	.body {
		padding: 5%;
		background-color: white;
	}
}
</style>
