<script setup lang="ts">
import { Server } from '@/config/server';
import type { ChatData } from '@/types/data';
import type { User } from '@/types/user';
import { onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';
import { fetchEventSource } from '@microsoft/fetch-event-source';

const data = ref([] as ChatData[]);
const avatar = ref('');
const message = ref('');
const buttonShow = ref(false);
onShow(() => {
    const user = uni.getStorageSync('user') as User;
    avatar.value = user.avatar;
})
const change = () => {
    if(message.value === ''){
        buttonShow.value = false;
    }else buttonShow.value = true;
}
const send = async () => {
    data.value.push({quiz: message.value, reply: '......'});
    console.log("---->")
    // let sse = new EventSource(Server + '/chat/sse');

    // // 监听SSE消息事件
    // sse.onmessage = function (event) {
    //     console.log('Received a message:', event);
    //     if(event.lastEventId=="[START]"){
    //         data.value[data.value.length - 1].reply = '';
    //     }else if(event.lastEventId=="[END]"){
    //         sse.close();
    //     }else
    //         data.value[data.value.length - 1].reply = data.value[data.value.length - 1].reply.concat(event.data);
    // }
    // const sse = new EventSource(Server + '/api/sse');
    // sse.onmessage = (ev) => {
    //     console.log(ev.data);
    // };


    fetchEventSource(Server + '/chat/sse', {
        onmessage(ev) {
            console.log(ev.data);
        }
    });
}
</script>

<template>
    <view>
        <view class="u-p-t-20 u-p-l-10" v-for="item in data">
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
                    <up-row class="direction-y">
                        <up-col span="12">
                            <up-text class="text" :text="item.reply"></up-text>
                        </up-col>
                    </up-row>
                </up-col>
            </up-row>
        </view>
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
                    <u-button type="primary" text="发送" @click="send()"></u-button>
                </up-col>
                <up-col span="1.5" v-else="!buttonShow" textAlign="center">
                    <u-icon name="plus-circle" size="32"></u-icon>
                </up-col>
                
            </up-row>
        </view>
    </view>
</template>

<style scoped lang="scss">
page{
    background-color: #fafafb;
}
.direction-y {
    display: flex;
    flex-direction: column; // 垂直方向排列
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
.position {
    position:fixed;
    top:89%;
    width: 100%;
}
</style>