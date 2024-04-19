<script setup lang="ts">
import { getSchoolList, searchSchoolByKeyword } from '@/api/school';
import type { School } from '@/api/school/type';
import { setUserSchoolBySchoolId } from '@/api/user/user';
import { onLoad, onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';

const keyword = ref('')
const userId = ref('')
const list = ref([] as School[])
const loading = ref(true)

const search = () => {
    searchSchoolByKeyword(keyword.value)
        .then((res) => {
            list.value = res as School[];
        })
}

const setSchool = (item : School) => {
    // console.log("---")
    setUserSchoolBySchoolId(item.id)
        .then(() => {
            back()
        })
}

onLoad((res) => {
    // console.log(res)
    userId.value = (res as {userId: string})?.userId;
})

onShow(() => {
    getSchoolList()
        .then((res) => {
            list.value = res as School[];
            loading.value = false;
        })
})

const back = () => {
    uni.navigateBack()
}
</script>

<template>
    <view class="body">
        <up-loading-page :loading="loading" loading-text="加载中..."></up-loading-page>
        <view class="head">
            <view class="navbar">
                <up-icon @click="back" name="arrow-left" size="28"></up-icon>
                <up-search @search="search()" placeholder="请输入关键字" v-model="keyword" :showAction="false"></up-search>
            </view>
        </view>
        <view class="content">
            <scroll-view class="scroll" scroll-y="true">
                <view @click="setSchool(item)" v-for="(item, index) in list">
                    <up-cell @click="setSchool(item)" :title="item.name"></up-cell>
                </view>
            </scroll-view>
        </view>
    </view>
</template>

<style scoped lang="scss">
page{
  height: 100%;
}
.body {
    display: flex;
    flex-direction: column;
    height: 100%;
    .head {
        padding: 5%;
        background-color: white;
        width: 100%;
        .navbar {
            display: flex;
            flex-direction: row;
            width: 80%;
        }
    }
    .content {
        height: 100%;
        .scroll {
            height: 100%;
            display: flex;
            flex-direction: column;
        }
    }
}
</style>