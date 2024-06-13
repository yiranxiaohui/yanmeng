<script setup lang="ts">
import type { AuthInfo } from '@/api/auth/types';
import { sendMessage } from '@/api/chat/chat';
import type { Chat } from '@/api/chat/types';
import { ip } from '@/config/server';
import { onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';
import yIcon from '@/components/y-icon.vue'
import { send } from '@/store/teacher';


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
const submit = () => {
    const reply = ref('......')
    data.value.push({quiz: message.value, reply: reply.value});
    // send(message.value, reply).then((res) => {
    //     console.log();
    // })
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
            <view class="row">
                <view class="button-left">
                    <y-icon name="yuyin-sen" :size="32" color="#fff"></y-icon>
                </view>
                <view class="input">
                    <up-input
                        placeholder="请输入内容"
                        border="surround"
                        v-model="message"
                        @change="change"
                    ></up-input>
                </view>
                <view class="button-right">
                    <y-icon name="biaoqing-sen" :size="32" color="#fff"></y-icon>
                    <u-button v-if="buttonShow" type="primary" text="发送" @click="submit()"></u-button>
                    <y-icon v-else name="tianjia-sen" :size="30" color="#fff"></y-icon>
                </view>
            </view>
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
    background-color: #dddddd56;
    height: 100%;
    display: flex;
    flex-direction: column-reverse; // 垂直方向排列
    .position {
        width: 100%;
        // height: 10%;
        .row {
            background-color: #fff;
            padding: 1%;
            display: flex;
            flex-direction: row;
            .input {
                width: 92%;
                background-color: #ededed3f;
            }
            .button-left {
                background-color: #fff;
                margin-left: 1%;
                margin-right: 1%;
                width: 10%;
                display: flex;
                justify-content: center;
                align-items: center;
            }
            .button-right {
                background-color: #fff;
                margin-left: 2%;
                margin-right: 2%;
                width: 25%;
                display: flex;
                justify-content: space-between;
                align-items: center;
            }
        }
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