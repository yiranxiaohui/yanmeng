<script setup lang="ts">
import { onLoad } from '@dcloudio/uni-app';
import { getStudyRoom } from '@/api/st/st';
import type { StudyRoom } from '@/types/data';
import type { MyResult } from "@/types/request";
import SelectState from "@/pages/template/select-state.vue";

import { ref } from 'vue';
const stData = ref({} as StudyRoom);
const date = ref('')
const sub = ref(true)
const selectState = ref(0)
const show = ref(false)
const title = ref('提示')
const content = ref('您预约的是当前时间段，需要在20分钟内签到，确认预约？')
const select = (stId: number) => {
    selectState.value = stId;
    sub.value = false;
}
const submit = () => {
    show.value = true;
}

onLoad((data) => {
    const st = data as StudyRoom
    // console.log(st.stId)
    getStudyRoom(st.stId).then((res : MyResult) => {
        if(res.code == 200){
            stData.value = res.data
            // console.log(stData.value)
            // console.log(date.value)
        }
    })
})
</script>

<template>
    <view class="body">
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
            <view class="row">
                <u-row justify="start" class="u-p-t-10">
                    <u-col span="3">
                        <select-state :textSpan="4" text="已选" color="#1296db" />
                    </u-col>
                    <u-col span="3">
                        <select-state :textSpan="5" text="可选" color="white" />
                    </u-col>
                    <u-col span="3">
                        <select-state :textSpan="6" text="不可选" color="gray" />
                    </u-col>
                </u-row>
            </view>
            <scroll-view scroll-y="true" class="list">
                <view class="content">
                    <view v-for="(item, key) in stData.seatTotal" class="box" :key="key" @click="select(item)">
                        <u-row>
                            <u-col span="12" textAlign="center">
                                <i v-if="selectState === item" class="custom-icon custom-icon-zuowei-active" style="font-size: 25px;"></i>
                                <i v-else class="custom-icon custom-icon-zuowei" style="font-size: 25px;"></i>
                            </u-col>
                        </u-row>
                        <u-row>
                            <u-col span="12" textAlign="center">
                                <up-text v-if="selectState === item" type="primary" :text="item" align="center"></up-text>
                                <up-text v-else type="info" :text="item" align="center"></up-text>
                            </u-col>
                        </u-row>
                    </view>
                </view>
            </scroll-view>
        </view>
        <view class="button">
            <u-button v-if="sub" color="#c7c7c7">请选择座位</u-button>
            <u-button v-else type="primary" @click="submit">提交</u-button>
        </view>
    </view>
    <view>
		<u-modal :show="show" :title="title" @cancel="show = false" @close="show = false"
            :content='content' :showCancelButton="true" :closeOnClickOverlay="true">
            <view class="slot-content">
				<rich-text :nodes="content"></rich-text>
			</view>
        </u-modal>
	</view>
</template>

<style lang="scss" scoped>
page{
    height: 100%;
}
.body{
    height: 100%;
    display: flex;
    flex-direction: column;
    .button{
        height: 10%;
        display: flex;
        flex-direction: column;
        justify-content: center;
    }
}
.seat{
    display: flex;
    flex-direction: column;
    background-color: rgb(239, 239, 239);
    height: 80%;
    width: 100%;
}
.box{
    display: flex;
    flex-direction: column;
    margin: 9px;
    width: 50px;
    border: #c7c7c7 solid 2px;
    border-radius: 5px;
}
.list{
        padding-top: 10px;
        display: flex;
        width: 100%;
        height: 92%;
        flex-direction: row;
        .content{
            display: flex;
            flex-direction: row;
            flex-wrap: wrap;
            justify-content: space-between;
        }
    }
</style>