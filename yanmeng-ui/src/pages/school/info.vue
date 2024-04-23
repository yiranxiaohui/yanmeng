<script setup lang="ts">
import { getSchoolInfo } from '@/api/school';
import type { School } from '@/api/school/type';
import { onLoad } from '@dcloudio/uni-app';
import { reactive, ref } from 'vue';

const id = ref(0)
const schoolData = ref({} as School)
const tabeList = reactive([{
    name: '院校简介'
}])
onLoad((param) => {
    id.value = (param as {id: number})?.id;
    init()
})
const init = () => {
    getSchoolInfo(id.value)
        .then((res) => {
            schoolData.value = res as School;
        })
}
</script>

<template>
    <view class="content">
        <view class="head">
            <view class="left">
                <up-avatar style="background-color: white;" size="55" :src="schoolData.badgeUrl"></up-avatar>
            </view>
            <view class="center">
                <view class="col">
                    <up-text class="name" lines="1" size="20" color="white" :text="schoolData.name" wordWrap="break-word"></up-text>
                    <up-text class="province" lines="1" size="14" align="center" color="white" :text="schoolData.province"></up-text>
                </view>
                <view class="tag-list">
                    <up-tag class="u-m-r-10" borderColor="rgba(7, 55, 160, 0.158)" size="mini" color="white" v-if="schoolData.is985" text="985工程" plain > </up-tag>
                    <up-tag class="u-m-r-10" borderColor="rgba(7, 55, 160, 0.158)" size="mini" color="white" v-if="schoolData.is211" text="211工程" plain > </up-tag>
                    <up-tag class="u-m-r-10" borderColor="rgba(7, 55, 160, 0.158)" size="mini" color="white" v-if="schoolData.isGood" text="双一流" plain > </up-tag>
                    <up-tag class="u-m-r-10" borderColor="rgba(7, 55, 160, 0.158)" size="mini" color="white" v-if="!schoolData.is985 && !schoolData.is211 && !schoolData.isGood" text="双非院校" plain > </up-tag>
                </view>
            </view>
        </view>
        <view class="tabes">
            <up-tabs :list="tabeList" @click=""></up-tabs>
        </view>
        <view class="body">
            <view class="top">
                <view class="line">
                </view>
                <up-text size="16" text="院校介绍" :bold="true"></up-text>
            </view>
            <view class="text">
                <up-text :text="schoolData.introduction" type="info"></up-text>
            </view>
            <!-- <view class="top"> -->
                <!-- <view class="line"> -->
                <!-- </view> -->
                <!-- <up-text size="16" text="奖助学金" :bold="true"></up-text> -->
            <!-- </view> -->
            <!-- <view class="text"> -->
                <!-- <view>{{ schoolData.scholarship }}</view> -->
                <!-- <up-text :text="schoolData.scholarship" type="info"></up-text> -->
            <!-- </view> -->
        </view>
    </view>
</template>

<style scoped lang="scss">
page {
    background-color: rgba(192, 211, 211, 0.26);
    height: 100%;
}
.content {
    .head {
        border-radius: 10px;
        padding: 3%;
        display: flex;
        flex-direction: row;
        background-color: rgba(15, 84, 231, 0.932);
        .left {
            padding: 3%;
        }
        .center {
            width: 80%;
            padding: 3%;
            .col {
                display: flex;
                flex-direction: row;
                padding-bottom: 3%;
            }
            .tag-list {
                padding: 3%;
            }
        }
    }
    .tabes {
        display: flex;
        justify-content: center;
        align-items: center;
    }
    .body {
        margin: 5%;
        border-radius: 10px;
        background-color: white;
        .top {
            padding: 3%;
            display: flex;
            flex-direction: row;
            .line {
                border-radius: 50px;
                width: 4px;
                background-color: rgb(15, 121, 207);
                margin-right: 3%;
            }
        }
        .text {
            padding: 3%;
        }
    }
}
</style>