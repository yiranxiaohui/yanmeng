<script setup lang="ts">

const toSearch = () => {
    uni.navigateTo({
        url: '/pages/message/search/index'
    })
}

</script>

<template>
    <view class="content">
        <view class="head">
            <view class="right">
                <up-icon @click="toSearch" name="plus" size="32"></up-icon>
            </view>
        </view>
        <view class="body">
            <view>
                <up-avatar></up-avatar>
            </view>
        </view>
    </view>

</template>

<style scoped lang="scss">
page {
    height: 100%;
    width: 100%;
}
.content {
    height:100%;
    width: 100%;
    background-color: whitesmoke;
    .head {
        display: flex;
        height: 10%;
        background-color: white;
        justify-content: flex-end;
    }
}

</style>