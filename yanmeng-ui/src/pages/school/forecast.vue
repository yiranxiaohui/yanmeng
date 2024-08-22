<script setup lang="ts">
import { getSchoolBadge, predictedScore } from '@/api/school';
import type { Score } from '@/api/school/type';
import { onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';

const schoolName = ref('')
const majorName = ref('')

type School = {
    name: string,
    badge: string,
    major: string,
    score: number,
    isShow: boolean
}

const data = ref({} as School)
const init = () => {
    
}

const search = () => {
    predictedScore(schoolName.value, majorName.value)
        .then((res) => {
            let r = res as Score;
            data.value.score = r.total;
            data.value.name = schoolName.value;
            data.value.major = majorName.value;
            getSchoolBadge(schoolName.value)
                .then((res) => {
                    data.value.badge = res as string;
                    data.value.isShow = true;
                })
        })
}
onShow(() => {
    init()
})
</script>

<template>
    <view class="content">
        <view class="head">
            <up-text class="text" text="学校名" :bold="true"></up-text>
            <up-search v-model="schoolName" placeholder="请输入学校名" :showAction="false"></up-search>
        </view>
        <view class="head">
            <up-text class="text" text="专业关键词" :bold="true"></up-text>
            <up-search v-model="majorName" placeholder="请输入专业" :showAction="false"></up-search>
        </view>
        <view class="button" @click="search">
            <up-button style="border-radius: 10px;" text="查询" type="primary"></up-button>
        </view>
        <view class="school">
            <up-text text="院校分数预测" :bold="true" align="center" size="22"></up-text>
            <view class="show" v-if="data.isShow">
                <up-avatar align="center" :src="data.badge" :size="200"></up-avatar>
                <view>
                    <up-text :text="data.name" align="center" size="22"></up-text>
                    <up-text :text="data.major" type="info" align="center" size="18"></up-text>
                    <up-text :text="'预测分数：' + data.score + ' 分'" type="info" align="center" size="18"></up-text>
                </view>
            </view>
        </view>
    </view>
</template>

<style scoped lang="scss">
.content {
    .head {
        display: flex;
        flex-direction: column;
        padding-left: 5%;
        padding-right: 5%;
        .text {
            padding: 3%;
        }
    }
    .button {
        padding-top: 3%;
        padding-bottom: 3%;
        padding-left: 20%;
        padding-right: 20%;
    }
    .school {
        display: flex;
        flex-direction: column;
        justify-content: center;
        padding: 5%;
        align-items: center;
        .show {
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
        }
    }
}
</style>