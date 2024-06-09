<script setup lang="ts">
import {ref} from "vue";
import { onShow } from "@dcloudio/uni-app";
import type { AuthInfo } from "@/api/auth/types";
import { checkLoginStatus, getAuthInfo } from "@/store/user ";
import { checkVersion, updateVersion } from "@/store/app";
import type { MyResult } from "@/utils/request";
import type { Version } from "@/api/version/type";

const user = ref({} as AuthInfo)
const loginStatus = ref(false)
const showVersion = ref(false)
const progress = ref(0)
const task = ref({} as UniApp.DownloadTask)
const versionInfo = ref({} as Version)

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

const version = () => {
	showVersion.value = true;
	checkVersion().then((res) => {
        console.log(res);
		versionInfo.value = res as Version;
	})
}

const update = () => {
	task.value = updateVersion(versionInfo.value.version);
	task.value.onProgressUpdate((res) => {
		progress.value = res.progress;
		// console.log('下载进度' + res.progress);
		// if(res.progress > 50){
			// task.value.abort();
		// }
	})
}

const cancel = () => {
	showVersion.value = false;
	task.value.abort();
	progress.value = 0;
	task.value = {} as UniApp.DownloadTask;
}

onShow(() => {
  loginStatus.value = checkLoginStatus();
  user.value = getAuthInfo();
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
			  <u-cell @click="clear()" icon="setting" title="清除缓存"></u-cell>
			  <u-cell @click="version()" icon="setting" title="版本更新"></u-cell>
		  </u-cell-group>
		</view>
	</view>
	<up-popup mode="center" :round="10" :show="showVersion" @close="showVersion = false" @open="showVersion = true">
		<view class="popup">
			<view class="view">
				<view>
					<up-text text="版本" align="center"></up-text>
					<up-text :text="versionInfo.version" align="center"></up-text>
				</view>
				<view>
					<up-text text="更新内容" align="center"></up-text>
					<up-text :text="versionInfo.content" align="center"></up-text>
				</view>
				<up-text text="下载进度" align="center"></up-text>
				<up-line-progress :percentage="progress"></up-line-progress>
				<view class="buttonView">
					<up-button class="button" @click="cancel" type="primary" text="取消"></up-button>
					<up-button class="button" @click="update" type="primary" text="更新"></up-button>
				</view>
			</view>
		</view>
	</up-popup>
  </view>
</template>

<style lang="scss" scoped>
page{
//   background-color: #ededed;
	height: 100%;
	width: 100%;
}
.content {
	background-color: #ededed;
	height: 100%;
	width: 100%;
	.user-box{
		background-color: #f8f8f8;
	}
	.body {
		padding: 5%;
		background-color: white;
	}
	.popup {
		width: 70vw;
		display: flex;
		flex-direction: column;
		.view {
			margin: 10%;
			.buttonView {
				display: flex;
				flex-direction: row;
				padding-top: 10%;
				.button {
					margin: 5%;
				}
			}
		}
	}
}
</style>
