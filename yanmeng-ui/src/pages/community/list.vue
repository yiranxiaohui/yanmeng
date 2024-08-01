<script setup lang="ts">
import { ref } from 'vue';
import { onShow } from '@dcloudio/uni-app';
import { getAllCommunity, getCommunityList } from '@/api/community';
import type { Community } from '@/api/community/types';
import type { AuthInfo } from '@/api/auth/types';

const keyword = ref('')
const imageSrc = ref('/static/logo.png')
const authInfo = ref({} as AuthInfo)

const comData = ref([] as Community[])
const plazaData = ref([] as Community[])

const createCommunity = () => {
    uni.navigateTo({
        url: 'create'
    });
}

const toCommunity = (communityId : string) => {
    uni.navigateTo({
        url: 'index?id=' + communityId
    });
}

onShow(() => {
    authInfo.value = uni.getStorageSync('authInfo') as AuthInfo;
    getCommunityList().then((res) => {
        comData.value = res;
    });
    getAllCommunity().then((res) => {
        plazaData.value = res;
    })
})

</script>

<template>
    <view class="body">
        <view class="list">
            <view class="title">
                <up-text text="我的社区" :bold="true"></up-text>
            </view>
            <view class="content" v-for="item in comData" @click="toCommunity(item.id)">
                <image class="image" :src="imageSrc" mode="aspectFill"></image>
                <view class="text">
                    <up-text :text="item.name"></up-text>
                    <view class="textAvatar">
                        <up-text :text="item.author.nickname"></up-text>
                        <up-avatar :src="item.author.avatar" :size="24"></up-avatar>
                    </view>
                </view>
            </view>
        </view>
        <view class="create">
            <view>
                <up-text class="text" type="info" text="创建专属社区，建设优质社群" align="center"></up-text>
                <up-button icon="plus" class="button" text="创建社区" type="success" @click="createCommunity"></up-button>
            </view>
        </view>
        <view class="plaza">
            <view class="title">
                <up-text text="社区广场" :bold="true"></up-text>
            </view>
            <view class="list">
                <view class="content" v-for="item in plazaData" @click="toCommunity(item.id)">
                    <image class="image" :src="imageSrc" mode="aspectFill"></image>
                    <view class="text">
                        <up-text :text="item.name"></up-text>
                        <view class="textAvatar">
                            <up-text :text="item.author.nickname"></up-text>
                            <up-avatar :src="item.author.avatar" :size="24"></up-avatar>
                        </view>
                    </view>
                </view>
            </view>
        </view>
        <view style="height: 10%;"></view>
    </view>
</template>

<style scoped lang="scss">
page{
    height: 100%;
    width: 100%;
}
.body{
    background-color: whitesmoke;
    display: flex;
    flex-direction: column;
    padding: 3%;
    .list{
        border-radius: 15px;
        margin-top: 3%;
        display: flex;
        flex-direction: column;
        background-color: white;
        .title {
            padding: 3%;
        }
        .content {
            padding-left: 3%;
            padding-bottom: 3%;
            padding-bottom: 3%;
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
    }
    .create{
        border-radius: 15px;
        display: flex;
        flex-direction: column;
        justify-content: center;
        margin-top: 3%;
        background-color: white;
        width: 100%;
        height: 100px;
        .button {
            margin-top: 3%;
            width: 35%;
            border-radius: 15px;
        }
    }
    .plaza {
        margin-top: 3%;
        background-color: white;
        border-radius: 15px;
        .title {
            padding: 3%;
        }
        .list{
            margin-top: 3%;
            display: flex;
            flex-direction: row;
            flex-flow: wrap;
            .content {
                width: 45%;
                margin-bottom: 3%;
                padding-right: 2%;
                .image {
                    width: 100%;
                }
                .text {
                    background-color: #fafafb;
                    padding: 1%;
                    .textAvatar{
                        display: flex;
                        flex-direction: row;
                    }
                }
            }
        }
        // .list:nth-child(2n-1){
        //     margin-left: 2%;
        // }
    }
}

</style>