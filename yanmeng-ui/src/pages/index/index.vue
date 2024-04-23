<script setup lang="ts">
import { getCourseList } from '@/api/course/course'
import type { Course } from '@/api/course/types'
import { onShow } from '@dcloudio/uni-app'
import { ref } from 'vue'
const listSwiper = ref([
	'/static/1.jpg',
	'/static/2.jpg',
])
const keyword = ref('')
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
const toCourse = (item: Course) => {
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

<template>
	<view>
		<u-search class="search" placeholder="请输入你要查询的内容" v-model="keyword"></u-search>
		<u-swiper
			class="u-flex"
			:list="listSwiper"
			imgMode="aspectFill"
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
			<view class="grid">
				<view @click="toCourse(item)" class="item" v-for="(item, index) in courseList" :key="index">
					<view class="view">
						<u-image :src="item.cover" width="80" height="80"></u-image>
						<up-text :text="item.title" align="center" size="10" lines="2"></up-text>
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<style land="scss" scoped>
page{
	/* background-color: rgba(202, 201, 178, 0.281); */
	background-color: #ededed;
	height: 100%;
}
.search {
	padding: 3%;
}
.course {
	margin: 3%;
	border-radius: 10px;
	/* border: 2px rgba(189, 181, 175, 0.452) solid; */
	/* background-color: white; */
	/* background-color: rgba(145, 165, 57, 0.329); */
	.grid {
		display: flex;
		flex-wrap: wrap;
		justify-content: center;
		.item {
			margin: 3%;
			width: 40%;
			.view {
				border-radius: 10px;
				background-color: rgba(80, 170, 68, 0.329);
				display: flex;
				flex-direction: column;
				align-items: center;
				padding: 4%;
			}
		}
	}
}
</style>
