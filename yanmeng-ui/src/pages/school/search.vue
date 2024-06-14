<script setup lang="ts">
import { getGraduateSchoolList } from '@/api/school';
import type { School } from '@/api/school/type';
import type { Page } from '@/types/index';
import { onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';

const value = ref({
    value1: 1,
    value2: 2
})
const options1 = ref([
    {
        label: '全部',
        value: 1
    },
    {
        label: '北京市',
        value: 2
    }
])
const options2 = ref([{
    label: '全部',
    value: 1
}])
const pages = ref({
    pageNumber: 1,
    pageSize: 10,
} as Page<School>);
const keyword = ref('')
const loadStatus = ref(false)
const data = ref({} as School[])
onShow(() => {
    init()
})
const init = () => {
    pages.value = {pageNumber: 1, pageSize: 10} as Page<School>
    getGraduateSchoolList(pages.value.pageNumber, pages.value.pageSize, keyword.value)
        .then((res) => {
            pages.value = (res as Page<School>);
            data.value = pages.value.records;
        })
}
const nextPage = () => {
    loadStatus.value = true;
    pages.value.pageNumber++;
    if(pages.value.pageNumber > pages.value.totalPage){
        loadStatus.value = false;
        return;
    }
    getGraduateSchoolList(pages.value.pageNumber, pages.value.pageSize, keyword.value)
        .then((res) => {
            if(res != null){
                pages.value = res as Page<School>;
                data.value = data.value.concat(pages.value.records);
                loadStatus.value = false;
            }
        })
}
const toSchoolInfo = (item : School) => {
    uni.navigateTo({
        url: '/pages/school/info?id='+item.id
    })
}
const search = () => {
    pages.value.pageNumber = 1;
    data.value = [];
    getGraduateSchoolList(pages.value.pageNumber, pages.value.pageSize, keyword.value)
        .then((res) => {
            pages.value = res as Page<School>;
            data.value = data.value.concat(pages.value.records);
            loadStatus.value = false;
        })
}
</script>

<template>
    <view class="content">
        <view class="search">
            <up-search @search="search()" placeholder="搜索院校名称" v-model="keyword" :clearabled="true" :show-action="false"></up-search>
        </view>
        <view class="dropdown">
            <u-dropdown :border-bottom="true">
                <u-dropdown-item v-model="value.value1" title="所在地区" :options="options1"></u-dropdown-item>
                <u-dropdown-item v-model="value.value2" title="院校属性" :options="options2"></u-dropdown-item>
                <u-dropdown-item v-model="value.value2" title="院校类型" :options="options2"></u-dropdown-item>
            </u-dropdown>
        </view>
        <view class="listView">
            <up-list class="list" style="max-height: 100%;" @scrolltolower="nextPage()">
                <up-list-item @click="toSchoolInfo(item)" v-for="(item, index) in data" :key="index">
                    <view class="view">
                        <view class="left">
                            <up-avatar :size="55" :src="item.badgeUrl"></up-avatar>
                        </view>
                        <view class="center">
                            <view class="col">
                                <up-text class="name" lines="1" :text="'['+(index+10000)+'] ' + item.name" wordWrap="break-word"></up-text>
                                <up-text class="province" lines="1" size="14" align="center" color="white" :text="item.province"></up-text>
                            </view>
                            <view class="tag-list">
                                <up-tag class="u-m-r-10" size="mini" v-if="item.is985" text="985工程" plain > </up-tag>
                                <up-tag class="u-m-r-10" size="mini" v-if="item.is211" text="211工程" plain > </up-tag>
                                <up-tag class="u-m-r-10" size="mini" v-if="item.isGood" text="双一流" plain > </up-tag>
                                <up-tag class="u-m-r-10" size="mini" v-if="!item.is985 && !item.is211 && !item.isGood" text="双非院校" plain > </up-tag>
                            </view>
                        </view>
                    </view>
                </up-list-item>
            </up-list>
        </view>
        <up-loading-page :loading="loadStatus" bgColor="hsla(0, 100%, 50%, 0)"></up-loading-page>
    </view>
</template>

<style scoped lang="scss">
page{
    height: 100%;
    width: 100%;
}
.content {
    background-color: rgba(205, 205, 219, 0.281);
    height: 100%;
    width: 100%;
    display: flex;
    flex-direction: column;
    align-items: center;
    .search {
        // background-color: white;
        height: 4%;
        // margin-left: 10%;
        // margin-right: 10%;
        padding-top: 3%;
        padding-bottom: 2%;
        width: 90%;
    }
    .dropdown {
        display: flex;
        flex-direction: row;
        padding: 2%;
        height: 5%;
        width: 100%;
    }
    .listView {
        max-height: 86%;
        // height: 100%;
        width: 90%;
        .list {
            // max-width: 100%;
            // height: 700px;
            flex: 1 1 auto;
            display: flex;
            .view {
                // width: 90%;
                display: flex;
                flex-direction: row;
                // justify-content: center;
                background-color: white;
                border-radius: 10px;
                margin-top: 3%;
                .left {
                    justify-content: left;
                    padding: 3%;
                }
                .center {
                    width: 80%;
                    display: flex;
                    flex-direction: column;
                    padding: 3%;
                    .col {
                        display: flex;
                        flex-direction: row;
                        // width: 100%;
                        .name {
                            flex-grow: 3;
                            // width: 80%;
                        }
                        .province {
                            // width: 60px;
                            background-color: rgba(100, 99, 97, 0.445);                            
                        }

                    }
                    .tag-list {
                        // padding: 3%;
                        padding-top: 3%;
                        padding-right: 3%;
                    }
                }
            }
        }
    }
}
</style>