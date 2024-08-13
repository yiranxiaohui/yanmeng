<script setup lang="ts">
import {ref} from "vue";
import { onShow } from "@dcloudio/uni-app";
import yUpdate from "@/components/y-update.vue";
import yInfo from "@/pages/my/components/y-info.vue"
import yClean from "@/components/y-clean.vue";
import yIcon from "@/pages/my/components/y-icon.vue";


const showVersion = ref(false)

onShow(() => {

})

const navTo = (index: number) => {
	if(index == 1) {
		uni.navigateTo({
			url: '/pages/my/article/list/index'
		});
	}
}

</script>

<template>
  <view class="content">
	<yInfo></yInfo>
	<view class="user">
		<y-icon name="tiezi" :size="28" text="帖子" @click="navTo(1)"></y-icon>
		<y-icon name="pinglun" :size="28" text="评论"></y-icon>
		<y-icon name="shoucangjia" :size="28" text="收藏"></y-icon>
		<y-icon name="zanguo" :size="28" text="赞过"></y-icon>
	</view>
	<view class="body">
		<view class="u-m-t-20">
		  <u-cell-group>
				<y-clean></y-clean>
			  	<u-cell @click="showVersion = true" icon="setting" title="版本更新"></u-cell>
		  </u-cell-group>
		</view>
	</view>
	<y-update v-if="showVersion" @cancel="showVersion = false"></y-update>
  </view>
</template>

<style lang="scss" scoped>
page{
	height: 100%;
	width: 100%;
}
.content {
	background-color: whitesmoke;
	height: 100%;
	width: 100%;
	.user {
		margin: 4%;
		height: 10%;
		border-radius: 15px;
		background-color: white;
		display: flex;
		justify-content: space-between;
		padding-left: 5%;
		padding-right: 5%;
	}
	.body {
		padding: 5%;
		margin: 4%;
		border-radius: 15px;
		background-color: white;
	}
	
}
</style>
