<script setup lang="ts">
import { getQuestionTagList } from '@/api/question/question';
import type { Tag } from '@/api/question/types';
import { onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';


const tagList = ref([] as Tag[])
// const 

const toExec = () => {
    uni.navigateTo({
        url: '/pages/question/exec'
    })
}

onShow(() => {
    getQuestionTagList()
        .then((res) => {
            // console.log(res);
            tagList.value = res as Tag[];
        })
})

</script>

<template>
    <view class="body">
        <view class="head">
            <view class="scroll">
                <view @click="" v-for="(item, index) in tagList">
                    <view class="text">
                        <text class="world">{{ item.name }}</text>
                    </view>
                    
                </view>
            </view>
            <view class="" style="background-color: #fafafa;">
                <up-icon name="list-dot" size="40"></up-icon>
            </view>
        </view>
        <view class="content">
            <view class="exec" @click="toExec">
                <up-text text="刷题" align="center"></up-text>
            </view>
        </view>
    </view>
</template>

<style scoped lang="scss">
.body {
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    width: 100%;
    .head {
        display: flex;
        flex-direction: row;
        width: 100%;
        padding: 3%;
        .scroll {
            overflow-x: auto;
            display: flex;
            flex-direction: row;
            width: 100%;
            .text {
                padding: 3%;
                background-color: #fafafa;
                display: flex;
                flex-direction: column;
                .world {
                    // word-wrap: break-word;
                    white-space: nowrap;
                }
            }
        }
    }
    .content {
        width: 80%;
        height: 80%;
        background-color: #fff;
        .exec{
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100px;
            width: 100px;
            background-color: #2399c7;
        }
    }
}
</style>