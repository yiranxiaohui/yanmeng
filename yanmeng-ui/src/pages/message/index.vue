<script setup lang="ts">
import { getSessionList } from '@/api/chat';
import type { Session } from '@/api/chat/types';
import { onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';

const sessionList = ref([] as Session[]);

const toSearch = () => {
    uni.navigateTo({
        url: '/pages/message/search/index'
    })
}

const toChat = (sessionId: string, oppositeId: string) => {
    uni.navigateTo({
        url: '/pages/message/chat/index?sessionId='+sessionId+'&oppositeId='+oppositeId
    })
}

onShow(() => {
    init();
})

const init = () => {
    getSessionList()
        .then((res) => {
            sessionList.value = res as Session[];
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
            <up-list height="100%">
                <view class="session" v-for="(item, index) in sessionList">
                    <view class="item" @click="toChat(item.sessionId, item.opposite.id)">
                        <view class="left">
                            <up-avatar :src="item.opposite.avatar"></up-avatar>
                        </view>
                        <view class="center">
                            <up-text :text="item.opposite.nickname" :bold="true"></up-text>
                            <up-text v-if="item.latestMessage != null" :text="item.latestMessage.content"></up-text>
                        </view>
                        <view class="right">
                            <up-text v-if="item.latestMessage != null" :text="''+item.latestMessage.sendTime"></up-text>
							<!-- <uni-dateformat :date="item.latestMessage.sendTime==null"></uni-dateformat> -->
                        </view>
                    </view>
                    <up-line></up-line>
                </view>
            </up-list>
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
    background-color: whitesmoke;
    display: flex;
    flex-direction: column;
    .head {
        width: 94%;
        display: flex;
        height: 10%;
        background-color: white;
        justify-content: flex-end;
        border-radius: 15px;
        margin: 3%;
        .right {
            margin: 3%;
        }
    }
    .body {
        background-color: white;
        display: flex;
        height: 80%;
        border-radius: 15px;
        margin: 3%;
        width: 94%;
        display: flex;
        flex-direction: column;
        .session {
            width: 100%;
            display: flex;
            flex-direction: column;
            .item {
                width: 90%;
                display: flex;
                flex-direction: row;
                margin: 5%;
                .left {
                    width: 20%;
                    align-items: center;
                }
                .center {
                    width: 60%;
                }
                .right {
                    width: 20%;
                }
            }
        }
    }
}

</style>