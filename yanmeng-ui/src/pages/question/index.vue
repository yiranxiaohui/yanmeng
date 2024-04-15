<script setup lang="ts">
import { getQuestionTagList } from '@/api/question/question';
import type { Tag } from '@/api/question/types';
import { onLoad, onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';


const tagList = ref([] as Tag[])
const tagId = ref('')
const current = ref(0);

const toExec = () => {
    uni.navigateTo({
        url: '/pages/question/exec?tagId=' + tagId.value
    })
}

const select = (index : number) => {
    console.log(index)
    tagId.value = tagList.value.at(index)?.id as string;
}

const sectionChange = (index : number) => {
    current.value = index
}

onShow((res) => {
    getQuestionTagList()
        .then((res) => {
            // console.log(res);
            tagList.value = res as Tag[];
            tagId.value = tagList.value.at(0)?.id as string;
            console.log(tagId.value)
        })
})
</script>

<template>
    <view class="body">
        <view class="head">
            <view class="scroll">
                <view @click="select(index)" v-for="(item, index) in tagList">
                    <view class="text">
                        <up-text class="world" :text="item.name" wordWrap="break-word" align="center"></up-text>
                        <!-- <up-text text="1231" align="center"></up-text> -->
                    </view>
                </view>
            </view>
            <view class="" style="background-color: #fafafa;">
                <up-icon name="list-dot" size="30"></up-icon>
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
        margin: 3%;
        .scroll {
            overflow-x: auto;
            display: flex;
            flex-direction: row;
            width: 100%;
            align-items: center;
            .text {
                display: flex;
                flex-direction: column;
                width: 120px;
                justify-content: center;
                align-items: center;
                .world {
                    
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