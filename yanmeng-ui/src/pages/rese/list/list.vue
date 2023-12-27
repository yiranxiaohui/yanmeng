<script setup lang="ts">
import { onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';
import { getStudyRoomList } from '@/api/st/st';
import type { StudyRoom } from '@/types/data';

const dataList = ref(Array<StudyRoom>());

onShow(() => {
    getStudyRoomList().then((res) => {
        dataList.value = res.data as Array<StudyRoom>;
        console.log(dataList.value);
    })
});

const navTo = (stId : number) => {
    uni.navigateTo({
        url: '/pages/rese/list/seat/seat' + '?stId=' + stId
    })
}

</script>

<template>
    <view>
        <up-row class="u-m-b-20 u-m-t-20 position" justify="center" v-for="item in dataList">
            <view class="box-1">
                <up-row justify="center" class="u-m-t-20 u-m-l-15">
                    <u-col justify="start" span="12">
                        <up-text :text="item.building+'-'+item.floor+item.roomNum+'-'+item.purpose"></up-text>
                    </u-col>
                </up-row>
                <up-row justify="start" span="12" class="u-flex-x u-m-t-5">
                    <u-col span="9">
                        <u-row justify="start" span="12" class="u-m-t-20 u-m-l-15">
                            <u-col span="3">
                                <up-text text="开放时间"></up-text>
                            </u-col>
                            <u-col span="9">
                                <up-text :text="item.openTime+'-'+item.closeTime"></up-text>
                            </u-col>
                        </u-row>
                        <u-row justify="start" span="12" class="box-2 u-m-t-20 u-m-l-15">
                            <u-col span="6">
                                <up-text text="座位数"></up-text>
                            </u-col>
                            <u-col span="5">
                                <up-text :text="item.seatTotal"></up-text>
                            </u-col>
                        </u-row>
                    </u-col>
                    <u-col span="3" justify="center">
                        <u-button type="primary" class="button" text="选座" @click="navTo(item.stId)"></u-button>
                    </u-col>
                </up-row>
            </view>
        </up-row>
    </view>
</template>

<style lang="scss" scoped>
.box-2{
    width: 100px;
}
.box-1{
    border: #ededed solid 2px;;
    width: 350px;
    height: 100px;
    border-radius: 10px; 
}
.button{
    width: 50px;
    height: 50px;
}
</style>