<script setup lang="ts">
import { getQuestionTagList, getSubjectList } from '@/api/question/question';
import type { Subject, Tag, ViewCss } from '@/api/question/types';
import { onLoad, onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';


const tagList = ref([] as Tag[])
const tagId = ref('')
const index = ref(0)
const style = ref([] as ViewCss[])
const subjectList = ref([] as Subject[])
const photoList = ref([
  { id:'4570242534534534535', name: '数学', picture: 'https://power-orders.oss-cn-shenzhen.aliyuncs.com/1726672589283*math.png', info:'高等数学、线性代数、概率论与数理统计' },
  { id:'4878435345786435355', name: '英语', picture: 'https://power-orders.oss-cn-shenzhen.aliyuncs.com/1726672644795*english.png', info:'阅读理解、完形填空、写作' },
  { id:'7186554935465476096', name: '政治', picture: 'https://power-orders.oss-cn-shenzhen.aliyuncs.com/1726672556992*politics.png', info:'中国近现代史纲要、马克思主义基本原理' },
  { id:'5646478546345785675', name: '专业课', picture: 'https://power-orders.oss-cn-shenzhen.aliyuncs.com/1726672681046*professional.png', info:'计算机组成原理、操作系统、数据结构与算法' }
]);

const toExec = (item : any) => {
	if (item.id === '7186554935465476096') {
		uni.navigateTo({
			url: '/pages/subject/list?subjectId=' + item.id
		})
	}
}

onShow(() => {
  getSubjectList()
      .then((res) => {
        subjectList.value = res as Subject[];
      })
})

const keyword = ref('')
</script>

<template>
  <view class="body">
    <up-search
        margin="6%"
        placeholder="请输入搜索内容"
        v-model="keyword"
        :show-action="false"
        style="width: 80%"
    ></up-search>
    <view class="content">
      <h3>考研题单</h3>
      <view class="exec" @click="toExec(item)" v-for="(item, index) in photoList">
        <img :src="photoList[index].picture" alt="Subject Image" class="subject-image"/>
				<view class="info">
					<up-text class="text-0" :text="photoList[index].name" bold size="18"></up-text>
					<up-text class="text-1" :text="photoList[index].info" color='#909090' size="13"></up-text>
				</view>
      </view>
    </view>
  </view>
</template>

<style scoped lang="scss">
page {
  background-color: #fff;
  height: 100%;
}
.body {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  width: 100%;
  .h3 {
    margin: 6%;
  }
  .content {
    width: 90%;
    height: 90%;
    .exec{
      display: flex;
      justify-content: center;
      background-color: #f6f6ff;
      border-radius: 20px;
      margin: 6% 0;
			border: 1px solid #e3e3e3;
      .subject-image {
        height: 100px;
				border-radius: 20px;
      }
			.info {
				width: 100%;
				}
      .text-0 {
        padding: 8% 0 0 5%;
      }
			.text-1 {
			  padding: 2% 0 5% 5%;
				width: 90%;
			}
    }
  }
}
</style>