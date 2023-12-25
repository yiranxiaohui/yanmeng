<script setup lang="ts">
import { userInfo } from "@/api/user/user";
import type { User } from "@/types/user";
import {ref} from "vue";
import { onShow } from "@dcloudio/uni-app";
import type { MyResult } from "@/types/request";

const user = ref({} as User)
const loginStatus = ref(false)

const check = () => {
  if(loginStatus.value)
    uni.navigateTo({
      url: '/pages/my/info/info'
    })
  else
    uni.navigateTo({
        url: '/pages/my/login/login'
    })
}

onShow(() => {
  console.log("my页面加载-->")
  const tempUser = uni.getStorageSync('user')
  if(!tempUser){
    loginStatus.value = false
    if(uni.getStorageSync('token') == null) console.log("未登录")
    else userInfo().then((data : MyResult) => {
      if(data.code == 200){
        user.value = data.data
        uni.setStorageSync('user', user.value);
        loginStatus.value = true
      }
    })
  }else{
    loginStatus.value = !!user.value
    user.value = tempUser;
  }
})
</script>

<template>
  <view>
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
      </u-cell-group>
    </view>
  </view>
</template>

<style lang="scss">
page{
  background-color: #ededed;
}

.camera{
  width: 54px;
  height: 44px;

  &:active{
    background-color: #ededed;
  }
}
.user-box{
  background-color: #f8f8f8;
}
.u-cell-group {
  background-color: #fff;
}
</style>
