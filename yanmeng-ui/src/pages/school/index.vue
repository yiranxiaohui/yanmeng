<script setup lang="ts">

const toSchool = () => {
    uni.navigateTo({
        url: '/pages/school/recommend'
    })
}
const searchSchool = () => {
    uni.navigateTo({
        url: '/pages/school/search'
    })
}
</script>

<template>
    <view class="content">
        <view class="recommend">
            <view class="row1" @click="toSchool">
                <view class="col">
                    <up-text text="院校智能推荐"></up-text>
                    <up-text text="AI推荐你最优院校" type="info" size="12"></up-text>
                </view>
                <i class="custom-icon custom-icon-tuijian1" style="font-size: 30px;"></i>
            </view>
            <view class="row2">
                <view class="col">
                    <up-text text="专业推荐"></up-text>
                    <up-text text="适合你的考研专业" type="info" size="12"></up-text>
                </view>
                <i class="custom-icon custom-icon-tuijian" style="font-size: 30px;"></i>
            </view>
        </view>
        <view class="search">
            <view class="row" @click="searchSchool">
                <i class="custom-icon custom-icon-xuexiao" style="font-size: 30px;"></i>
                <up-text text="查院校"></up-text>
            </view>
            <view class="row">
                <i class="custom-icon custom-icon-zhuanyetisheng" style="font-size: 30px;"></i>
                <up-text text="查专业"></up-text>
            </view>
            <view class="row">
                <i class="custom-icon custom-icon-luqufenshubiao" style="font-size: 30px;"></i>
                <up-text text="查分数线"></up-text>
            </view>
            <view class="row">
                <i class="custom-icon custom-icon-yuanxiaoduibi" style="font-size: 30px;"></i>
                <up-text text="院校对比"></up-text>
            </view>
        </view>
    </view>
</template>

<style scoped lang="scss">
page{
    // background-color: rgba(0,0,0,0.020);
    background-color: #ededed;
    height: 100%;
}
.content{
    padding-top: 30%;
    .recommend {
        display: flex;
        flex-direction: row;
        padding: 5%;
        // border: 1px rgba(245, 245, 245, 0.507) solid;
        border-radius: 10px;
        justify-content: center;
        .row1 {
            background-color: rgba(20, 170, 207, 0.267);
            // margin: 3%;
            padding: 5%;
            border-radius: 10px;
            justify-content: center;
            display: flex;
            flex-direction: row;
            align-items: center;
        }
        .row2 {
            border-radius: 10px;
            margin-left: 3%;
            padding: 5%;
            background-color: rgba(190, 138, 42, 0.267);
            // padding-left: 3%;
            // padding-right: 3%;
            justify-content: center;
            display: flex;
            flex-direction: row;
            align-items: center;
        }
    }
    .search {
        display: flex;
        flex-direction: row;
        justify-content: center;
        .row {
            display: flex;
            flex-direction: column;
            padding: 5%;
            justify-content: center;
            align-items: center;
        }
    }
}
</style>