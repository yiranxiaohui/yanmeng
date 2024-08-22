<script setup lang="ts">
import { getCourseList, getCourseRecommend } from '@/api/course/course'
import type { Course } from '@/api/course/types'
import { onShow } from '@dcloudio/uni-app'
import { ref } from 'vue'
import YUpdate from "@/components/y-update.vue";

const listSwiper = ref([
  '/static/0.png',
	'/static/1.jpg',
  '/static/2.jpg',
  '/static/3.jpg',
])
const keyword = ref('')
const baseList = ref([
  { url: '/pages/search/index', iconSrc: '/static/home/search.png', title: 'AI搜索' },
  { url: '/pages/school/index', iconSrc: '/static/home/college.png', title: '院校信息' },
  { url: '/pages/school/heat', iconSrc: '/static/home/choose-school.png', title: '热力图' },
  { url: '/pages/rese/rese', iconSrc: '/static/home/study-room.png', title: '自习室' },
  { url: '/pages/question/index', iconSrc: '/static/home/review-questions.png', title: '刷题' },
  { url: '/pages/search/question', iconSrc: '/static/home/search-questions.png', title: 'AI搜题' },
  { url: '/pages/teacher/apply', iconSrc: '/static/home/senior.png', title: 'AI择校' },
  { url: '/pages/school/forecast', iconSrc: '/static/home/apply.png', title: '分数预测' },
])
const courseList = ref([
	{id:1, name: ''}
] as Course[])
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
	// console.log('onShow')
	// 获取课程列表
	getCourseRecommend()
		.then(res => {
		    courseList.value = res as Course[]
			console.log(courseList.value);
		})
})
</script>

<template>
	<view class="body">
		<view class="search">
			<u-search placeholder="请输入你要查询的内容" v-model="keyword"></u-search>
		</view>
		<view class="swiper">
			<u-swiper :list="listSwiper" imgMode="aspectFill"></u-swiper>
		</view>
		<u-divider text="分割线" :dot="true"></u-divider>
		<view class="content-grid">
			<u-grid :border="false" @click="click" col="4">
				<u-grid-item class="u-p-b-30" v-for="(baseListItem,baseListIndex) in baseList"
					:key="baseListIndex">
					<up-image :customStyle="{paddingTop:20+'rpx'}" class="grid-icon"
						:src="baseListItem.iconSrc" width="25px" height="25px" :size="22"></up-image>
					<text class="grid-text">{{baseListItem.title}}</text>
				</u-grid-item>
			</u-grid>
			<u-toast ref="uToast" />
		</view>
		<u-divider text="分割线" :dot="true"></u-divider>
		<view class="course">
			<up-text style="padding-left: 3%; padding-top: 3%;" text="推荐课程列表" size="17" :bold="true"></up-text>
			<view class="item" v-for="(item, index) in courseList">
				<view class="left">
					<u-image :src="item.cover" width="80" height="100"></u-image>
				</view>
				<view>
					<up-text class="text" :text="item.name" :bold="true"></up-text>
					<up-text class="text" :text="item.description" type="info" size="12"></up-text>
					<up-text class="text" text="￥0" type="success"></up-text>
					<up-text class="text" text="10人参加" type="info"></up-text>
				</view>
			</view>
		</view>
		<y-update :time="0"></y-update>
	</view>
</template>

<style lang="scss" scoped>
page {
	height: 100%;
}
.body {
	height: 100%;
	background-color: whitesmoke;
	display: flex;
	flex-direction: column;
	overflow-y: auto;
	.search {
		display: flex;
		align-items: center;
		height: 4%;
		padding: 2%;
		margin: 3%;
		border-radius: 15px;
		background-color: white;
	}
	.swiper {
		padding-left: 3%;
		padding-right: 3%;
		border-radius: 15px;
	}
	.content-grid {
		background-color: white;
		margin-left: 3%;
		margin-right: 3%;
		border-radius: 15px;
	}
	.course {
		margin: 3%;
		border-radius: 10px;
		background-color: white;
		// padding-bottom: 3%;
		// margin-bottom: 3%;
		.item {
			border-radius: 10px;
			display: flex;
			flex-direction: row;
			margin: 3%;
			padding: 2%;
			background-color: #ededed5d;
			.left {
				padding-right: 1%;
			}
			.text {
				padding: 1%;
			}
		}
	}
}
</style>
