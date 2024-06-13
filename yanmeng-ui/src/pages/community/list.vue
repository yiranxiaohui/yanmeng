<script setup lang="ts">
import { ref } from 'vue';
import { onShow } from '@dcloudio/uni-app';
import { getCommunityList } from '@/api/community';
import type { Community } from '@/api/community/types';
import type { AuthInfo } from '@/api/auth/types';

const keyword = ref('')
const imageSrc = ref('/static/logo.png')
const authInfo = ref({} as AuthInfo)

const comData = ref([] as Community[])

const createCommunity = () => {
    uni.navigateTo({
        url: 'create'
    });
}

const toCommunity = (communityId : number) => {
    uni.navigateTo({
        url: 'index?id=' + communityId
    });
}

onShow(() => {
    authInfo.value = uni.getStorageSync('authInfo') as AuthInfo;
    getCommunityList().then((res) => {
        comData.value = res;
    });
})

</script>

<template>
    <view class="body">
        <u-search class="search"
                placeholder="日照香炉生紫烟" v-model="keyword"></u-search>
        <view class="list">
            <view class="content" v-for="item in comData" @click="toCommunity(item.id)">
                <image class="image" :src="imageSrc" mode="aspectFill"></image>
                <view class="text">
                    <up-text :text="item.name"></up-text>
                    <view class="textAvatar">
                        <up-text :text="authInfo.nickname"></up-text>
                        <up-avatar :src="authInfo.avatar" :size="24"></up-avatar>
                    </view>
                </view>
            </view>
        </view>
        <view class="create">
            <view>
                <up-row class="row">
                    <up-col span="8" class="u-m-b-15">
                        <up-text type="info" text="创建专属社区，建设优质社群" align="center"></up-text>
                    </up-col>
                    <up-col span="6">
                        <up-button icon="plus" class="button" text="创建社区" type="success" @click="createCommunity"></up-button>
                    </up-col>
                </up-row>
            </view>
        </view>
    </view>
</template>

<style scoped lang="scss">
page{
    background-color: #ededed;
    height: 100%;
}
.body{
    margin-left: 5%;
    margin-right: 5%;
}
.list{
    display: flex;
    flex-direction: row;
    flex-wrap: wrap;
    justify-content: flex-start;

}
.content {
    padding-top: 3%;
    margin-left: 5%;
    margin-right: 5%;
    width: 40%;
    height: 200px;
    display: flex;
    flex-direction: column;
    justify-content: center;
    border-radius: 20px;
    .image {
        width: 100%;
    }
    .text {
        background-color: #fafafb;
        padding: 5px;
        .textAvatar{
            display: flex;
            flex-direction: row;
        }
    }
}
.create{
    display: flex;
    flex-direction: column;
    justify-content: center;
    .row{
        display: flex;
        flex-direction: column;
        align-items: stretch;
        .button{
            border-radius: 30px;
        }
    }
    margin-top: 5%;
    background-color: #fafafb;
    // background-color: #ededed;
    width: 100%;
    height: 100px;
}
.search {
    padding-top: 10px;
    padding-bottom: 10px;
}

</style>@/api/community/community@/api/community