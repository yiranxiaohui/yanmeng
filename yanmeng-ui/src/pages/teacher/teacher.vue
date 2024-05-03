<script setup lang="ts">
import type { AuthInfo } from '@/api/auth/types';
import { sendMessage } from '@/api/chat/chat';
import type { Chat } from '@/api/chat/types';
import { ip } from '@/config/server';
import { onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';
const data = ref([] as Chat[]);
const avatar = ref('');
const message = ref('');
const buttonShow = ref(false);
const anchor = ref(0);

onShow(() => {
    const authInfo = uni.getStorageSync('authInfo') as AuthInfo;
    avatar.value = authInfo.avatar;
})
const change = () => {
    if(message.value === ''){
        buttonShow.value = false;
    }else buttonShow.value = true;
}
const send = () => {
    data.value.push({quiz: message.value, reply: '......'});
    const authInfo = uni.getStorageSync('authInfo') as AuthInfo;
    var socketTask = uni.connectSocket({
        url: 'ws://'+ip+'/chat/websocket/' + authInfo.userId,
        complete: ()=> {},
        fail: () => {
            console.log('连接失败');
        }
    });
    socketTask.onOpen(function (res) {
        sendMessage(message.value);
        // console.log("WebSocket连接已打开！");
    })
    socketTask.onMessage(function (res) {
        if(res.data === 'END'){
            anchor.value = data.value.length - 1;
            socketTask.close({});
            message.value = '';
        }else if(res.data === 'START'){
            data.value[data.value.length - 1].reply = '';
        }else{
            data.value[data.value.length - 1].reply = data.value[data.value.length - 1].reply.concat(res.data);
        }
        // console.log('收到服务器内容：' + res.data);
    })
    socketTask.onError(function (res) {
        console.log('WebSocket连接打开失败，请检查！');
    });
}
</script>

<template>
    <view class="content">
        <view class="position">
            <up-row>
                <up-col span="10.5">
                    <up-input
                        placeholder="请输入内容"
                        border="surround"
                        v-model="message"
                        @change="change"
                    ></up-input>
                </up-col>
                <up-col span="1.5" v-if="buttonShow">
                    <u-button id="event-source" type="primary" text="发送" @click="send()"></u-button>
                </up-col>
                <up-col span="1.5" v-else="!buttonShow" textAlign="center">
                    <u-icon name="plus-circle" size="32"></u-icon>
                </up-col>
            </up-row>
        </view>
        <scroll-view scroll-y="true" class="list">
            <view class="u-p-t-20 u-p-l-10" v-for="(item, index) in data" :key="index">
                <up-row align="top" justify="end">
                    <up-col span="9.8" textAlign="right">
                        <up-text class="text" :text="item.quiz"></up-text>
                    </up-col>
                    <up-col span="1.3">
                        <u-avatar
                            :src="avatar"
                            fontSize="22"
                        ></u-avatar>
                    </up-col>
                </up-row>

                <up-row align="top" class="u-p-t-20">
                    <up-col span="1.3">
                        <u-avatar
                            src="../../static/tabbar/teacher.png"
                            fontSize="22"
                        ></u-avatar>
                    </up-col>
                    <up-col span="9.5">
                        <view>
                            <!-- <up-text class="text" :text="item.reply"></up-text> -->
                            <u-parse class="text" :content="item.reply"></u-parse>
                        </view>
                    </up-col>
                </up-row>
            </view>
        </scroll-view>
    </view>
</template>

<style scoped lang="scss">
page{
	// background-color: rgba(202, 201, 178, 0.281);
    // background-color: #ededed;
	height: 100%;
}
.text {
    padding: 5px;
    background-color: #fff;
    border: 1px solid #e0e0e0;
    border-radius: 10px;
    width: 300px;
    min-height: 50px;
    display: flex;
    flex-wrap: wrap;
}
.content {
    height: 100%;
    display: flex;
    flex-direction: column-reverse; // 垂直方向排列
    .position {
        width: 100%;
    }
    .list {
        display: flex;
        height: 100%;
        flex-direction: column;
        .direction-y {
            display: flex;
            flex-direction: column; // 垂直方向排列
        }
    }
}

</style>