<script setup lang="ts">
import type { AuthInfo } from '@/api/auth/types';
import { createSession } from '@/api/chat';
import { Session } from '@/api/chat/types';
import { followUser, searchUser } from '@/api/user';
import type { User } from '@/api/user/types';
import { getAuthInfo, getUserId } from '@/store/user ';
import { ref } from 'vue';

const keyword = ref('')
const userList = ref([] as User[])

const search = () => {
    searchUser(keyword.value)
        .then((res) => {
            userList.value = res as User[];
        })
}

const follow = (userId : String) => {
    followUser(userId)
}

const toChat = (id : string) => {
    const userId = getUserId() as string;
    createSession({userList: [userId, id]} as Session)
        .then((res) => {
            const sessionId = (res as Session).sessionId;
            uni.navigateTo({
                url: '/pages/message/chat/index?sessionId='+sessionId
            })
        }).catch((err) => {
            console.log(err);
        })

}

</script>

<template>
    <view class="content">
        <view class="search">
            <up-search @click="search" @search="search" @custom="search" placeholder="请输入你需要查找的关键字" bgColor="white" v-model="keyword"></up-search>
        </view>
        <view class="list">
            <view class="item" v-for="(item, index) in userList">
                <view class="left" @click="toChat(item.id)">
                    <view class="avatar">
                        <up-avatar :src="item.avatar"></up-avatar>
                    </view>
                    <view class="center">
                        <up-text :text="item.nickname"></up-text>
                        <up-text :text="item.username"></up-text>
                    </view>
                </view>
                <view class="right">
                    <up-button @click="follow(item.id)" icon="plus" style="height: 42%; width: 90%;" :plain="true" type="primary" shape="circle" text="关注"></up-button>
                </view>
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
    min-height: 100%;
    background-color: whitesmoke;
    width: 100%;
    display: flex;
    flex-direction: column;
    align-items: center;
    // overflow-y: auto;
    .search {
        margin-top: 2%;
        width: 90%;
        background-color: white;
        border-radius: 15px;
    }
    .list {
        display: flex;
        flex-direction: column;
        align-items: center;
        width: 90%;
        margin-top: 2%;
        .item {
            width: 100%;
            background-color: white;
            height: 70px;
            display: flex;
            margin-bottom: 2%;
            border-radius: 15px;
            .left {
                display: flex;
                width: 75%;
                .avatar {
                    width: 20%;
                    display: flex;
                    align-items: center;
                    justify-content: center;
                }
                .center {
                    display: flex;
                    flex-direction: column;
                    width: 60%;
                    padding: 2%;
                }
            }
            .right {
                display: flex;
                align-items: center;
                width: 25%;
                padding-right: 2%;
            }
        }
    }
}
</style>