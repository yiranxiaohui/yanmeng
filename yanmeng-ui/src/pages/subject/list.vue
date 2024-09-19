<script setup lang="ts">
import { getSubjectBySubjectId } from '@/api/question/question';
import type { Subject } from '@/api/question/types';
import { onLoad, onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';

const subjectId = ref('')
const dataList = ref([] as Subject[])

onLoad((msg) => {
    subjectId.value = (msg as {subjectId: string})?.subjectId;
})
onShow(() => {
    init()
})
const init = () => {
    getSubjectBySubjectId(subjectId.value)
        .then((res) => {
            let subject = res as Subject[];
			// console.log('///')
			console.log(subject)
            dataList.value = subject[0]?.child as unknown as Subject[];
			// console.log('***')
            dataList.value.forEach(i => {
                i.isShow = false;
            });
			// console.log('---')
            // console.log(dataList.value)
        })
}
const toExec = (i : Subject) => {
    uni.navigateTo({
        url: '/pages/question/exec?id=' + i.id
    })
}
</script>

<template>
    <view>
        <view class="content">
						<view class="progress-container">
								<span class="text">学习进度</span>
								<up-line-progress :percentage="10" activeColor="#3894ff" class="progress-bar"></up-line-progress>
						</view>
            <view class="item" v-for="(i, index) in dataList">
                <view @click="i.isShow = !i.isShow" class="row">
                    <up-icon v-if="i.isShow" name="arrow-down"></up-icon>
                    <up-icon v-else name="arrow-right"></up-icon>
                    <up-text :text="i.name"></up-text>
                </view>
                <view @click="toExec(j)" class="row2" v-if="i.isShow" v-for="(j, index) in i.child">
                    <up-text :text="j.name" size="13"></up-text>
                </view>
            </view>
        </view>
    </view>
</template>

<style scoped lang="scss">
#page {
    background-color: rgba(179, 221, 231, 0.479);
    height: 100%;
}
.progress-container {
    display: flex;
    align-items: center;
}
.text {
		font-weight: bold;
}
.u-line-progress {
    flex-grow: 1;
    margin-left: 10px;
}
.content {
    display: flex;
    padding: 3%;
    flex-direction: column;
    // width: 100%;
    // justify-content: left;
    // width: auto;
    .item {
        padding: 3%;
        margin-top: 3%;
        background-color: #fff;
        box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
        border-radius: 10px;
        .row {
            display: flex;
        }
        .row2 {
            border-top: 2px rgba(0, 0, 0, 0.1) solid;
            padding: 2% 0 2% 5%;
            margin: 1%;
        }
    }
}
</style>