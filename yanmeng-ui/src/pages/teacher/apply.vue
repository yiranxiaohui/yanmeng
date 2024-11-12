<script setup lang="ts">
import type { AuthInfo } from '@/api/auth/types';
import { inquiry } from '@/api/chat';
import type { Chat, Message } from '@/api/chat/types';
import { onLoad } from '@dcloudio/uni-app';
import { ref } from 'vue';
import yIcon from '@/components/y-icon.vue'

const quiz = ref('');
const chat = ref([] as Chat[]);
const session = ref('')
const authInfo = ref({} as AuthInfo)
const size = ref(1)


const submit = () => {
    chat.value.push({quiz: quiz.value, reply: '···'});
    inquiry({
        sessionId: session.value, content: quiz.value,
        sender: {
            id: '',
            username: '',
            password: '',
            nickname: '',
            sex: '',
            avatar: '',
            phone: '',
            email: '',
            school: ''
        },
        sendTime: ''
    })
        .then((res) => {
            console.log(res);
            const {sessionId, content} = res as Message;
            session.value = sessionId;
            chat.value[size.value].reply = content;
            size.value++;
        })
    quiz.value = '';
}
onLoad(() => {
    init();
})
const init = () => {
    authInfo.value = uni.getStorageSync('authInfo') as AuthInfo;
    chat.value.push({quiz: '', reply: '我是研梦平台的报考助教，专注于提供针对性的考研咨询服务。'})
}
</script>

<template>
    <view class="content">
        <view class="list">
            <up-list style="height: 100%;">
                <up-list-item v-for="(item, index) in chat" :key="index">
                    <view class="user" v-if="item.quiz != ''">
                        <up-text class="text" :text="item.quiz"></up-text>
                        <up-avatar class="avatar" :src="authInfo.avatar"></up-avatar>
                    </view>
                    <view class="row">
                        <up-avatar class="avatar" src="http://web.yunnet.top:19000/yanmeng/avatar/teacher.png"></up-avatar>
                        <ua-markdown :source="item.reply" class="text" />
                    </view>
                </up-list-item>
            </up-list>
        </view>
        <view class="bottom">
            <y-icon class="icon" name="yuyin" :size="32" color=""></y-icon>
            <view class="input">
                <up-input v-model="quiz" style="border-radius: 10px;" @confirm="submit()"
                    placeholder="请输入内容" border="surround"></up-input>
            </view>
            <y-icon class="icon" name="biaoqing" :size="32" color=""></y-icon>
            <y-icon class="icon" name="tianjia" :size="32" color=""></y-icon>
        </view>
    </view>
</template>

<style scoped lang="scss">
page {
    height: 100%;
}
.content {
    background-color: #ededed6d;
    height: 100%;
    display: flex;
    flex-direction: column;
    .list {
        height: 94%;
        .row {
            display: flex;
            flex-direction: row;
            padding: 3%;
            .avatar {
                display: flex;
                align-items: center;
                justify-content: center;
                // padding-top: 5%;
                // margin-right: 2%;
            }
            .text {
                background-color: white;
                border-radius: 10px;
                padding: 3%;
            }
        }
        .user {
            display: flex;
            flex-direction: row;
            padding: 3%;
            .avatar {
                display: flex;
                align-items: center;
                justify-content: center;
                margin-left: 2%;
            }
            .text {
                background-color: white;
                border-radius: 10px;
                padding: 3%;
            }
        }
    }
    .bottom {
        background-color: #f0ebeb7e;
        height: 6%;
        display: flex;
        flex-direction: row;
        align-items: center;
        .input {
            width: 80%;
            padding-left: 1%;
            padding-right: 1%;
        }
        .icon {
            padding-left: 1%;
            padding-right: 1%;
        }
    }
}
</style>