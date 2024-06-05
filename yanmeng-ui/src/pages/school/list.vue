<script setup lang="ts">
import { getSchoolList, getSchoolPageList, searchSchoolByKeyword } from '@/api/school';
import type { School } from '@/api/school/type';
import { setUserSchoolBySchoolId } from '@/api/user/user';
import type { Page } from '@/types';
import { onLoad, onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';

const keyword = ref('')
const userId = ref('')
const list = ref([] as School[])
const loading = ref(true)
const page = ref({
    pageNumber: 1,
    pageSize: 30
} as Page<School>)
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
    userId.value = (res as {userId: string})?.userId;
})

onShow(() => {
    init();
    getSchoolPageList(page.value)
        .then((res) => {
            page.value = res as Page<School>;
            console.log(res)
            list.value = page.value.records;
            loading.value = false;
        })
})

const init = () => {
    page.value = {pageNumber: 1, pageSize: 10} as Page<School>
}

const back = () => {
    uni.navigateBack()
}
const nextPage = () => {
    // loadStatus.value = true;
    page.value.pageNumber++;
    if(page.value.pageNumber > page.value.totalPage){
        // loadStatus.value = false;
        return;
    }
    getSchoolPageList(page.value)
        .then((res) => {
            page.value = res as Page<School>;
            console.log(res)
            list.value = list.value.concat(page.value.records);
            loading.value = false;
        })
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
            <up-list @scrolltolower="nextPage()" style="height: 100%;">
                <up-list-item  v-for="(item, index) in list" :key="index">
                    <up-cell @click="setSchool(item)" :title="item.name"></up-cell>
                </up-list-item>
            </up-list>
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
        height: 91%;
    }
}
</style>