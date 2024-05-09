<script setup lang="ts">
import { getCourseList } from '@/api/course/course'
import type { Course } from '@/api/course/types'
import { onShow } from '@dcloudio/uni-app'
import { ref } from 'vue'
const listSwiper = ref([
  '/static/0.png',
	'/static/1.jpg',
  '/static/2.jpg',
  '/static/3.jpg',
])
const keyword = ref('')
const baseList = ref([
  { url: '', iconSrc: '/static/home/admissions.png', title: '招生信息' },
  { url: '/pages/school/index', iconSrc: '/static/home/college.png', title: '院校信息' },
  { url: '/pages/school/heat', iconSrc: '/static/home/choose-school.png', title: '热力图' },
  { url: '/pages/rese/rese', iconSrc: '/static/home/study-room.png', title: '自习室' },
  { url: '/pages/question/index', iconSrc: '/static/home/review-questions.png', title: '刷题' },
  { url: '', iconSrc: '/static/home/mall.png', title: '商城' },
  { url: '/pages/teacher/apply', iconSrc: '/static/home/senior.png', title: '1对1' },
  { url: '/pages/school/forecast', iconSrc: '/static/home/apply.png', title: '分数预测' },
])
const courseList = ref([
	{id:1, title: ''}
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
					<up-image :customStyle="{paddingTop:20+'rpx'}" class="grid-icon"
						:src="baseListItem.iconSrc" width="25px" height="25px" :size="22"></up-image>
					<text class="grid-text">{{baseListItem.title}}</text>
				</u-grid-item>
			</u-grid>
			<u-toast ref="uToast" />
		</view>
		<u-divider text="分割线" :dot="true"></u-divider>
		<view class="course">
			<up-text style="padding-left: 3%;" text="推荐课程列表" size="16"></up-text>
			<!-- <view class="grid">
				<view @click="toCourse(item)" class="item" v-for="(item, index) in courseList" :key="index">
					<view class="view">
						<u-image :src="item.cover" width="80" height="80"></u-image>
						<up-text :text="item.title" align="center" size="10" lines="2"></up-text>
					</view>
				</view>
			</view> -->
			<view class="item" v-for="(item, index) in courseList">
				<view class="left">
					<u-image :src="item.cover" width="80" height="100"></u-image>
				</view>
				<view>
					<up-text class="text" :text="item.title" :bold="true"></up-text>
					<up-text class="text" :text="item.description" type="info" size="12"></up-text>
					<up-text class="text" text="￥0" type="success"></up-text>
					<up-text class="text" text="10人参加" type="info"></up-text>
				</view>
			</view>
		</view>
	</view>
</template>

<style lang="scss" scoped>
#page {
	background-color: #ededed;
	height: 100%;
}
.search {
	padding: 3%;
}
.course {
	margin: 3%;
	border-radius: 10px;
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
	// .grid {
	// 	display: flex;
	// 	flex-wrap: wrap;
	// 	justify-content: center;
	// 	.item {
	// 		margin: 3%;
	// 		width: 40%;
	// 		.view {
	// 			border-radius: 10px;
	// 			background-color: rgba(80, 170, 68, 0.329);
	// 			display: flex;
	// 			flex-direction: column;
	// 			align-items: center;
	// 			padding: 4%;
	// 		}
	// 	}
	// }
}
</style>
