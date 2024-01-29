<script setup lang="ts">
import { onLoad } from '@dcloudio/uni-app';
import { getStudyRoom } from '@/api/st/st';
import type { StudyRoom } from '@/types/data';
import type { MyResult } from "@/types/request";
import SelectState from "@/pages/template/select-state.vue";

import { ref } from 'vue';
import moment from 'moment';
const stData = ref({} as StudyRoom);
const date = ref('')
let num = 0
onLoad((data) => {
    const st = data as StudyRoom
    console.log(st)
    getStudyRoom(st.stId).then((res : MyResult) => {
        if(res.code == 200){
            stData.value = res.data
            date.value = moment().format('YYYY-MM-DD')
            num = Math.trunc(stData.value.seatTotal / 4)
            console.log(num)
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
            <!-- <u-grid align="center" :col="6" class="u-p-l-20 u-p-r-20 u-p-t-20">
                <u-grid-item v-for="item in stData.seatTotal" class="box">
                    <i class="custom-icon custom-icon-zuowei" style="font-size: 20px;"></i>
                    <up-text type="info" :text="item" align="center"></up-text>c
                </u-grid-item>
            </u-grid> -->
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
    margin: 9px;
    height: 50px;
    border: #c7c7c7 solid 2px;
    border-radius: 5px;
}
</style>