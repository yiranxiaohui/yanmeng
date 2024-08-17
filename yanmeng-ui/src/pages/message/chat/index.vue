<script setup lang="ts">
import type { AuthInfo } from '@/api/auth/types';
import { getSessionMessageList, sendChatMessage } from '@/api/chat';
import type { Message } from '@/api/chat/types';
import { getUserInfoById } from '@/api/user';
import type { User } from '@/api/user/types';
import { getAuthInfo } from '@/store/user ';
import { onLoad, onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';
const sessionId = ref('');
const oppositeId = ref('')
const opposite = ref({} as User)
const user = ref({} as AuthInfo)
const messageList = ref([] as Message[])
const input = ref('')
onShow(() => {
    init();
})

onLoad((data) => {
    const res = data as {sessionId: string, oppositeId: string};
    sessionId.value = res.sessionId;
    oppositeId.value = res.oppositeId;
})

const init = () => {
    getUserInfoById(oppositeId.value)
        .then((res) => {
            opposite.value = res as User;
        })
    getSessionMessageList(sessionId.value)
        .then((res) => {
            messageList.value = res as Message[];
        })
    user.value = getAuthInfo();
}

const send = () => {
    if(input.value == '') return;
    sendChatMessage(
        input.value,
        sessionId.value,
        oppositeId.value
    ).then(() => {
        input.value = '';
        getSessionMessageList(sessionId.value)
        .then((res) => {
            messageList.value = res as Message[];
        })
    })
}
</script>

<template>
    <view class="content">
        <view class="list">
            <up-list height="100%">
                <view class="item" v-for="item in messageList">
                    <view class="left" v-if="item.sender == oppositeId">
                        <up-avatar class="avatar" :src="opposite.avatar"></up-avatar>
                        <view class="left-right">
                            <view class="time">
                                <!-- <up-text :size="10" :text="item.sendTime"></up-text> -->
								<uni-dateformat :date="item.sendTime" style="font-size: 10px;"></uni-dateformat>
                            </view>
                            <view class="text">
                                <view class="back">
                                    <up-text :text="item.content"></up-text>
                                </view>
                            </view>
                        </view>
                    </view>
                    <view class="right" v-else>
                        <view class="right-left">
                            <view class="time">
                                <!-- <up-text :size="10" align="right" :text="item.sendTime"></up-text> -->
								                <uni-dateformat :date="item.sendTime" style="font-size: 10px;margin-left: auto;"></uni-dateformat>
                            </view>
                            <view class="text">
                                <view class="back">
                                    <up-text align="right" :text="item.content"></up-text>
                                </view>
                            </view>
                        </view>
                        <up-avatar class="avatar" :src="user.avatar"></up-avatar>
                    </view>
                </view>
            </up-list>
        </view>
    
        <view class="bottom">
            <view class="input">
                <up-input v-model="input"></up-input>
            </view>
            <view>
                <up-button type="primary" text="发送" @click="send()" :disabled="input == ''"></up-button>
            </view>
        </view>
    </view>
</template>

<style lang="scss" scoped>
page {
    height: 100%;
    width: 100%;
}
.content {
    height: 100%;
    width: 100%;
    display: flex;
    flex-direction: column;
    align-items: center;
    background-color: whitesmoke;
    .list {
        height: 93%;
        width: 100%;
        display: flex;
        flex-direction: column;
        .item {
            align-items: center;
            margin: 3%;
            .left {
                width: 100%;
                height: 100%;
                display: flex;
                flex-direction: row;
                .left-right {
                    height: 100%;
                    width: 100%;
                    display: flex;
                    flex-direction: column;
                    .time {
                        display: flex;
                        align-items: end;
                        padding-bottom: 2%;
                        padding-left: 1%;
                    }
                    .text {
                        display: flex;
                        .back {
                            width: fit-content;
                            background-color: white;
                            padding: 3%;
                            border-radius: 15px;
                        }
                        justify-content: flex-start;
                    }
                }
                .avatar {
                    padding: 3%;
                }
            }
            .right {
                width: 100%;
                height: 100%;
                display: flex;
                flex-direction: row;
                .right-left {
                    height: 100%;
                    width: 100%;
                    display: flex;
                    flex-direction: column;
                    .time {
                        display: flex;
                        align-items: end;
                        padding-bottom: 2%;
                        padding-right: 1%;
                    }
                    .text {
                        display: flex;
                        .back {
                            width: fit-content;
                            background-color: white;
                            padding: 3%;
                            border-radius: 15px;
                        }
                        justify-content: flex-end;
                    }
                }
                .avatar {
                    padding: 3%;
                }
            }
        }
    }
    .bottom {
        width: 100%;
        height: 7%;
        display: flex;
        flex-direction: row;
        align-items: center;
        justify-content: center;
        background-color: white;
        .input {
            padding: 2%;
            width: 70%;
        }
    }
}
</style>