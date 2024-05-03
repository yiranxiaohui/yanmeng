<script setup lang="ts">
import { ref } from 'vue';

const baseList = ref([
  { title: '同步练习', url: '/pages/question/practise', iconSrc: '/static/questions/sync.png' },
  { title: '试卷', url: '', iconSrc: '/static/questions/paper.png' },
  { title: '错题本', url: '', iconSrc: '/static/questions/error.png' },
  { title: '知识诊断', url: '', iconSrc: '/static/questions/vial.png' },
  { title: '正在施工', url: '', iconSrc: '/static/questions/construction.png' }
]);
const click = (index : number) => {
  uni.navigateTo({
    url: baseList.value[index].url,
  })
}
</script>

<template>
  <view class="question">
    <view class="center-box">
      <u-grid :border="false" @click="click" col="3">
        <u-grid-item class="u-p-b-30" v-for="(baseListItem,baseListIndex) in baseList"
                     :key="baseListIndex">
          <up-image :customStyle="{paddingTop:20+'rpx'}" class="grid-icon"
                    :src="baseListItem.iconSrc" width="25px" height="25px" :size="22" style="margin: 5px"></up-image>
          <text class="grid-text">{{baseListItem.title}}</text>
        </u-grid-item>
      </u-grid>
    </view>
  </view>
</template>

<style scoped lang="scss">
.question {
  position: relative;
  width: 100%;
  height: 800px;
  background-image: url('@/static/questions/background.png');
  background-size: 100% 100%;
  background-position: center;
}
.center-box {
  background-color: #fff;
  position: absolute;
  width: 300px;
  top: 40%;
  left: 50%;
  transform: translate(-50%, -50%);
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  border-radius: 10px;
  padding: 10px;
  box-shadow: -1px 1px 3px rgba(0,0,0,0.3);
  &:before {
    content: '练习';
    position: absolute;
    top: -10px;
    left: 10px;
    background-color: #0087f9;
    color: white;
    padding: 2px 8px;
    border-radius: 5px;
    font-size: 12px;
    font-weight: bold;
    box-shadow: 1px 1px 3px rgba(0,0,0,0.3);
  }
}
.u-grid-item:nth-child(-n+3) {
  border-bottom: #ddd solid 1px;
}
.u-grid-item:nth-child(3n+2) {
  position: relative;
  padding-bottom: 30px;
  &:before, &:after {
    content: '';
    position: absolute;
    width: 1px;
    top: 50%;
    height: 80%;
    transform: translateY(-50%);
    background-color: #ddd;
  }
  &:before {
    left: 0;
  }
  &:after {
    right: 0;
  }
}
</style>