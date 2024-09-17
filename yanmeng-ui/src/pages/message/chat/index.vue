<script setup lang="ts">
import type { AuthInfo } from '@/api/auth/types';
import { sendChatMessage } from '@/api/chat';
import type { Message } from '@/api/chat/types';
import { getMessageList } from '@/store/message';
import type { MessageList } from '@/store/message';
import { getAuthInfo, getUserId } from '@/store/user ';
import { onLoad, onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';
const sessionId = ref('');
const user = ref({} as AuthInfo)
const userId = ref('')
const messageList = ref({} as MessageList)
const input = ref('')
onShow(() => {
    init();
})

onLoad((data) => {
    const res = data as {sessionId:string, userId:string};
    sessionId.value = res.sessionId;
    userId.value = getUserId() || '';
})

const init = () => {
    user.value = getAuthInfo();
    messageList.value = getMessageList() as MessageList;
}

const send = () => {
    if(input.value == '') return;
    sendChatMessage(
        input.value,
        sessionId.value,
    ).then(() => {
        input.value = '';
    })
}
</script>

<template>
    <view class="content">
        <view class="list">
            <up-list height="100%">
                <view class="item" v-for="item in messageList.message">
                    <view class="left" v-if="item.sender.id != userId">
                        <up-avatar class="avatar" :src="item.sender.avatar"></up-avatar>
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
                        justify-content: flex-start;
                        .back {
                            width: fit-content;
                            background-color: white;
                            padding: 3%;
                            border-radius: 15px;
                        }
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
                        justify-content: flex-end;
                        .back {
                            width: fit-content;
                            background-color: white;
                            padding: 3%;
                            border-radius: 15px;
                        }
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