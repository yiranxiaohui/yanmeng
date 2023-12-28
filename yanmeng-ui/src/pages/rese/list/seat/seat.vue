<script setup lang="ts">
import { onLoad } from '@dcloudio/uni-app';
import { getStudyRoom } from '@/api/st/st';
import type { StudyRoom } from '@/types/data';
import type { MyResult } from "@/types/request";
import SelectState from "@/pages/template/select-state.vue";
import yIcon from "@/pages/template/y-icon.vue";

import { ref } from 'vue';
import moment from 'moment';
const stData = ref({} as StudyRoom);
const date = ref('')
onLoad((data) => {
    const st = data as StudyRoom
    console.log(st)
    getStudyRoom(st.stId).then((res : MyResult) => {
        if(res.code == 200){
            stData.value = res.data
            date.value = moment().format('YYYY-MM-DD')
            console.log(stData.value)
            console.log(date.value)
        }
    })
})
</script>

<template>
    <view>
        <view class="u-m-l-10 u-m-r-10 u-m-t-10 u-m-b-10">
            <u-row class="u-m-l-20 u-m-b-10">
                <u-col span="12">{{ stData.building + '-' + stData.floor + stData.roomNum + '-' + stData.purpose }}</u-col>
            </u-row>
            <u-row class="u-m-l-20 u-m-b-10 u-m-r-20">
                <u-col span="10">
                    <up-text type="info" :text="date"></up-text>
                </u-col>
                <u-col span="2" justify="end">
                    <up-text type="info" align="center" text="座位"></up-text>
                </u-col>
            </u-row>
            <u-row class="u-m-l-20 u-m-b-10 u-m-r-20">
                <u-col span="5" justify="start">
                    <up-text type="info" text="选择使用时间"></up-text>
                </u-col>
                <u-col span="5">
                    <up-text type="primary" text="请选择"></up-text>
                </u-col>
                <u-col span="2" justify="end" >
                    <up-text text="未选择" align="center"></up-text>
                </u-col>
            </u-row>
        </view>
        <view class="seat">
            <u-row justify="start" class="u-p-t-10">
                <u-col span="3">
                    <select-state :textSpan="4" text="已选" color="blue" />
                </u-col>
                <u-col span="3">
                    <select-state :textSpan="5" text="可选" color="white" />
                </u-col>
                <u-col span="3">
                    <select-state :textSpan="6" text="不可选" color="gray" />
                </u-col>
            </u-row>
            <u-row justify="start" class="u-p-t-10">
                <y-icon name="zuowei"></y-icon>
                <!-- <u-icon name="zuowei" customPrefix="custom-icon"></u-icon> -->
                <i class="custom-icon custom-icon-zuowei"></i>
            </u-row>
        </view>
    </view>
</template>

<style lang="scss" scoped>
.seat{
    background-color: rgb(239, 239, 239);
    height: 400px;
    width: 100%;
}
.box{
    height: 10px;
    width: 10px;
}
</style>