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

const toExec = (item : Subject) => {
  uni.navigateTo({
    url: '/pages/subject/list?subjectId=' + item.id
  })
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
      <view class="exec" @click="toExec(item)" v-for="(item, index) in subjectList">
        <img :src="item.picture" alt="Subject Image" class="subject-image"/>
        <up-text class="text" :text="item.name" align="center" size="20"></up-text>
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
      margin: 6%;
      .subject-image {
        height: 100px;
      }
      .text {
        padding: 5%;
      }
    }
  }
}
</style>