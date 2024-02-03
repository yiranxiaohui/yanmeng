<script setup lang="ts">
import { onLoad } from '@dcloudio/uni-app';
import type { CommunityData } from '@/types/data';
import { ref } from 'vue';

const searchValue = ref('');
const labelData = ref(['最新', '复试算法训练营总结', '蓝星计划', '中标', '只看星主', '推荐']);

onLoad((option) =>{
    let communityData = option as CommunityData;
    // 获取社区id
    console.log(communityData.communityId)
})
const back = () => {
    uni.navigateBack();
}

</script>

<template>
    <view>
        <view class="head">
            <up-row class="u-p-t-20 u-p-b-20">
                <up-col span="1">
                    <u-icon name="arrow-left" size="28" @click="back()"></u-icon>
                </up-col>
                <up-col span="10">
                    <u-search placeholder="请输入你输入的内容" v-model="searchValue" :showAction="false"></u-search>
                </up-col>
                <up-col span="1">
                    <u-icon name="list" size="28"></u-icon>
                </up-col>
            </up-row>
        </view>
        <u-sticky offset-top="200">
            <u-scroll-list class="scroll" :indicator="false">
                <view v-for="(item, key) in labelData" :key="key" class="view-text">
                    <text class="text">{{ item }}</text>
                </view>
            </u-scroll-list>
        </u-sticky>
        <u-list>
            <u-list-item>
                
            </u-list-item>
        </u-list>
    </view>
</template>

<style scoped lang="scss">
.head{
    margin-top: 9%;
    background-color: #fafafa;
    height: 60px;
}
.scroll{
    display: flex;
    flex-direction: row;
    justify-content: flex-start;
    .view-text{
        padding: 10px;
        margin-left: 10px;
        width: 100%;
        border-radius: 10px;
        background-color: #fafafa;
        display: flex;
        .text{
            font-size: 18px;
            color: #333333;
            white-space: nowrap;
        }
    }
}
</style>