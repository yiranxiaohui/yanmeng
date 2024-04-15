<script setup lang="ts">
import { getQuestionTagList } from '@/api/question/question';
import type { Tag, ViewCss } from '@/api/question/types';
import { onLoad, onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';


const tagList = ref([] as Tag[])
const tagId = ref('')
const index = ref(0)
const style = ref([] as ViewCss[])

const toExec = () => {
    uni.navigateTo({
        url: '/pages/question/exec?tagId=' + tagId.value
    })
}

const select = (index : number) => {
    init();
    tagId.value = tagList.value.at(index)?.id as string;
    style.value[index].backgroundColor = '#1fc757';
    style.value[index].borderRadius = '10px';
}

onShow(() => {
    getQuestionTagList()
        .then((res) => {
            tagList.value = res as Tag[];
            tagId.value = tagList.value.at(0)?.id as string;
            init();
            style.value[index.value].backgroundColor = '#1fc757';
            style.value[index.value].borderRadius = '10px';
        })
})

const init = () => {
    style.value = []
    tagList.value.forEach(i => {
        style.value.push({backgroundColor: '#ffffff'} as ViewCss)
    })
}

</script>

<template>
    <view class="body">
        <view class="head">
            <view class="scroll" scroll-x="true">
                <view :style="style[index]" @click="select(index)" v-for="(item, index) in tagList">
                    <view class="text">
                        <text class="world">{{item.name}}</text>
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
                margin-left: 3%;
                margin-right: 3%;
                padding: 7px;
                border-radius: 10px;
                justify-content: center;
                // background-color: #2399c7;
                .world {
                    white-space: nowrap;
                }
            }
        }
    }
    .content {
        width: 80%;
        height: 80%;
        //background-color: #fff;
        .exec{
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100px;
            width: 100px;
            background-color: #2399c7;
            border-radius: 20px;
        }
    }
}
</style>