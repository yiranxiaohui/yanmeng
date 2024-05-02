<script setup lang="ts">
import { inquiry } from '@/api/chat';
import type { Chat, Message } from '@/api/chat/types';
import { ref } from 'vue';

const quiz = ref('');
const chat = ref([] as Chat[]);
const session = ref('')

const submit = () => {
    const data = {
        sessionId: session.value,
        content: quiz.value
    } as Message;
    console.log(data)
    inquiry(data)
        .then((res) => {
            const msg = quiz.value;
            const {sessionId, content} = res as Message;
            session.value = sessionId;
            chat.value.push({quiz: msg, reply: content});
            console.log(chat.value)
        })
}
</script>

<template>
    <view class="content">
        <view class="list">
            <up-list style="height: 100%;">
                <up-list-item v-for="(item, index) in chat" :key="index">
                    <up-avatar src="http://yanmeng.huinao.top:19000/yanmeng/avatar/teacher.png"></up-avatar>
                    <up-text :text="item.reply"></up-text>
                </up-list-item>
            </up-list>
        </view>
        <view class="bottom">
            <!-- <view> -->
                <y-icon class="icon" name="yuyin" :size="32"></y-icon>
                <view class="input">
                    <up-input v-model="quiz" style="border-radius: 10px;" @confirm="submit()"
                        placeholder="请输入内容" border="surround"></up-input>
                </view>
                <y-icon class="icon" name="biaoqing" :size="32"></y-icon>
                <y-icon class="icon" name="tianjia" :size="32"></y-icon>
            <!-- </view> -->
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
    }
    .bottom {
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