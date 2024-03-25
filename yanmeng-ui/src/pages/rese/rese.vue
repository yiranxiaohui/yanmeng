<script setup lang="ts">
import { onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';
import type { Rese } from "@/api/rese/types";
import { getLatelyReservation } from "@/api/rese/rese";

const nowRese = ref({});
const reseData = ref([] as Rese[]);
const baseList = ref([
	{ url: '/pages/rese/list/list', name: 'photo', title: '预约选座' },
	{ url: '/pages/rese/rese', name: 'lock', title: '快速选座' },
	{ url: '/pages/rese/rese', name: 'bookmark', title: '预约记录' },
	{ url: '/pages/rese/rese', name: 'star', title: '规则说明' },
])
const click = (index: number) => {
    uni.navigateTo({
      url: baseList.value[index].url,
    })
}
onShow(() => {
    getLatelyReservation()
        .then((data) => {
            reseData.value = data as Rese[];
        })
})
</script>

<template>
    <view>
        <view class="u-flex u-flex-y-center u-flex-around">
            <u-grid :border="false" @click="click" col="4" align="center">
                <u-grid-item v-for="(baseListItem,baseListIndex) in baseList"
                    :key="baseListIndex" :customStyle="{width:150+'rpx',height:200+'rpx'}">
                    <u-icon class="grid-icon"
                        :name="baseListItem.name" :size="22"></u-icon>
                    <text class="grid-text">{{baseListItem.title}}</text>
                </u-grid-item>
            </u-grid>
        </view>
        <u-divider lineColor="#333"></u-divider>
        <u-row justify="center" >
            <view class="box-1">
                <text class="u-flex u-m-t-10 u-m-l-10">当前预约</text>
                <view>
                    <u-row justify="center" class="u-flex-x">
                        <u-col justify="center" span="5">
                            <up-text align="center" color="white" text="暂无预约" size="30"></up-text>
                        </u-col>
                    </u-row>
                </view>
            </view>
        </u-row>
        <u-row justify="start" class="u-m-t-20 u-m-b-20 u-m-l-40">
            <up-text text="最近预约"></up-text>
        </u-row>
        <u-row class="u-m-b-20" justify="center" v-for="rese in reseData">
            <view class="box-2">
                <u-row justify="center" class="u-m-t-20 u-m-l-15">
                    <u-col justify="start" span="6">
                        <up-text :text="rese.reId+'号座位'"></up-text>
                    </u-col>
                    <u-col justify="end" span="6">
                        <up-text type="info" :text="rese.time"></up-text>
                    </u-col>
                </u-row>
                <u-row class="u-m-t-40 u-m-l-15">
                    <u-col justify="start" span="6">
                        <up-text type="info" :text="rese.location"></up-text>
                    </u-col>
                    <u-col span="2"></u-col>
                    <u-col justify="end" span="3">
                        <u-button type="primary" text="再次预约"></u-button>
                    </u-col>
                </u-row>
            </view>
        </u-row>
    </view>
</template>

<style lang="scss" scoped>
// page{
// 	background-color: #ededed;
// }
.box-1{
    background-color: rgb(201, 201, 201);
    width: 350px;
    height: 100px;
}

.box-2{
    border: #ededed solid 1px;;
    // background-color: white;
    width: 350px;
    height: 100px;
}
</style>