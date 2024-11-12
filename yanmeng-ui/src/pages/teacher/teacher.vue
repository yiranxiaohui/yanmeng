<script setup lang="ts">
import type { AuthInfo } from '@/api/auth/types';
import { sendMessage } from '@/api/chat/chat';
import type { Chat } from '@/api/chat/types';
import { ip } from '@/config/server';
import { onShow } from '@dcloudio/uni-app';
import { nextTick, ref } from 'vue';
import yIcon from '@/components/y-icon.vue'

const data = ref([] as Chat[]);
const avatar = ref('');
const message = ref('');
const buttonShow = ref(false);
const anchor = ref('');
const markdownToHtml = ref([] as string[])
const isSend = ref(false)

onShow(() => {
    const authInfo = uni.getStorageSync('authInfo') as AuthInfo;
    avatar.value = authInfo.avatar;
    // data.value.push({
    //     reply: '我是您的专属助教，请问您有什么需求吗',
    //     quiz: '你会什么？'
    // });
    // markdownToHtml.value[data.value.length - 1] = marked(data.value[data.value.length - 1].reply).toString()
})
const scrollTo  = async (elementId : number) => {
    anchor.value = '';
    await nextTick();
    anchor.value = 'item'+elementId;
}
const change = () => {
    if(message.value === ''){
        buttonShow.value = false;
    }else buttonShow.value = true;
}
const submit = () => {
    if(isSend.value) return;
    const reply = ref('......')
    data.value.push({quiz: message.value, reply: reply.value});
    scrollTo(data.value.length - 1)
    const authInfo = uni.getStorageSync('authInfo') as AuthInfo;
    var socketTask = uni.connectSocket({
        url: 'ws://'+ip+'/chat/websocket/' + authInfo.userId,
        complete: ()=> {},
        fail: () => {
            console.log('连接失败');
        },
        // success: () => {
        //     isSend.value = true;
        // }
    });
    socketTask.onOpen(function (res) {
        sendMessage(message.value);
        // console.log("WebSocket连接已打开！");
        message.value = '';
    })
    socketTask.onMessage(function (res) {
        if(res.data === 'END'){
            socketTask.close({});
            isSend.value = false;
            // markdownToHtml.value[data.value.length - 1] = marked(data.value[data.value.length - 1].reply).toString()
            scrollTo(data.value.length - 1)
        }else if(res.data === 'START'){
            isSend.value = true;
            data.value[data.value.length - 1].reply = '';
        }else{
            data.value[data.value.length - 1].reply = data.value[data.value.length - 1].reply.concat(res.data);
            markdownToHtml.value[data.value.length - 1] = data.value[data.value.length - 1].reply
            // markdownToHtml.value[data.value.length - 1] = parseNodes(data.value[data.value.length - 1].reply)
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
        <scroll-view scroll-y="true" class="list" :scroll-into-view="anchor">
            <view :id="'item'+index" v-for="(item, index) in data">
                <view class="row">
                    <view class="view">
                        <up-text class="text" :text="item.quiz"></up-text>
                    </view>
                    <view class="avatar">
                        <u-avatar
                            :src="avatar"
                            fontSize="22"
                        ></u-avatar>
                    </view>
                </view>
                <view class="row">
                    <u-avatar
                        src="http://web.yunnet.top:19000/yanmeng/avatar/teacher.png"
                        fontSize="22"
                    ></u-avatar>
                    <view class="view">
                        <ua-markdown :source="data[index].reply" class="text" />
                    </view>
                </view>
            </view>
        </scroll-view>
        <view class="buttom">
            <view class="button-left">
                <y-icon name="yuyin-sen" :size="32" color="#fff"></y-icon>
            </view>
            <view class="input">
                <up-input
                    placeholder="请输入内容"
                    border="surround"
                    v-model="message"
                    @change="change"
                    @confirm="submit()"
                ></up-input>
            </view>
            <view class="button-right">
                <y-icon class="left" name="biaoqing-sen" :size="32" color="#fff"></y-icon>
                <view  class="right">
                    <u-button v-if="buttonShow" type="primary" text="发送" @click="submit()"></u-button>
                    <y-icon v-else name="tianjia-sen" :size="30" color="#fff"></y-icon>
                </view>
            </view>
        </view>
    </view>
</template>

<style scoped lang="scss">
page{
	height: 100%;
    width: 100%;
}
.content {
    background-color: #dddddd56;
    height: 100%;
    display: flex;
    flex-direction: column;
    width: 100%;
    .list {
        height: 92%;
        width: 100%;
        .row {
            display: flex;
            flex-direction: row;
            padding: 3%;
            // width: 100%;
            .view {
                width: 85%;
                background-color: white;
                border-radius: 15px;
                margin-left: 2%;
                margin-right: 2%;
                .text {
                    padding: 3%;
                }
            }
        }
    }
    .buttom {
        display: flex;
        flex-direction: row;
        background-color: #fff;
        padding: 3%;
        height: 5%;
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
            width: 23%;
            display: flex;
            justify-content: space-between;
            align-items: center;
            .left {
                width: 40%;
            }
            .right {
                // padding: 3%;
                width: 45%;
            }
        }
        .input {
            flex: 1;
            background-color: #ededed3f;
        }
    }
}

</style>