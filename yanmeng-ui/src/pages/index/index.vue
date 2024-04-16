<template>
	<view>
		<u-search placeholder="日照香炉生紫烟" v-model="keyword"></u-search>
		<u-swiper
			class="u-flex"
			:list="listSwiper"
			imgMode="aspectFill"
			style="margin-top: 3%;"
		></u-swiper>
		<u-divider text="分割线" :dot="true"></u-divider>
		<view class="u-flex u-flex-y-center u-flex-around content u-m-l-30 u-m-r-30">
			<u-grid :border="false" @click="click" col="4">
				<u-grid-item class="u-p-b-30" v-for="(baseListItem,baseListIndex) in baseList"
					:key="baseListIndex">
					<u-icon :customStyle="{paddingTop:20+'rpx'}" class="grid-icon"
						:name="baseListItem.name" :size="22"></u-icon>
					<text class="grid-text">{{baseListItem.title}}</text>
				</u-grid-item>
			</u-grid>
			<u-toast ref="uToast" />
		</view>
		<u-divider text="分割线" :dot="true"></u-divider>
		<view class="course">
			<u-grid @click="toCourse()" col="2">
				<u-grid-item v-for="(item, index) in courseList" :key="index">
					<u-image :src="item.cover" width="40" height="40"></u-image>
				</u-grid-item>
			</u-grid>
		</view>
	</view>
</template>

<script setup lang="ts">
import { getCourseList } from '@/api/course/course'
import type { Course } from '@/api/course/types'
import { onShow } from '@dcloudio/uni-app'
import { ref } from 'vue'
const listSwiper = ref([
	'/static/1.jpg',
	'/static/2.jpg',
])
const keyword = ref('要看瀑布挂前川')
const baseList = ref([
	{ url: '/pages/rese/rese', name: 'photo', title: '招生信息' },
	{ url: '/pages/school/index', name: 'lock', title: '院校信息' },
	{ url: '/pages/rese/rese', name: 'file-text', title: '报名信息' },
	{ url: '/pages/rese/rese', name: 'bookmark', title: '自习室' },
	{ url: '/pages/question/index', name: 'edit-pen', title: '刷题' },
	{ url: '/pages/rese/rese', name: 'bag', title: '商城' },
	{ url: '/pages/rese/rese', name: 'server-man', title: '客服' },
	{ url: '/pages/rese/rese', name: 'more-circle', title: '更多' },
])
const courseList = ref([] as Course[])
const click = (index : number) => {
	uni.navigateTo({
      url: baseList.value[index].url,
    })
}
const toCourse = () => {
	uni.navigateTo({
		url: '/pages/course/play'
	})
}
onShow(() => {
	console.log('onShow')
	// 获取课程列表
	getCourseList()
		.then(res => {
		    courseList.value = res as Course[]
		})
})
</script>

<style land="scss" scoped>
.course {

}
</style>
