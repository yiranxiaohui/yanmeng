<script setup lang="ts">

const toExec = () => {
    uni.navigateTo({
        url: '/pages/question/exec'
    })
}

</script>

<template>
    <view class="body">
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
    justify-content: center;
    align-items: center;
    height: 100vh;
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