<script setup lang="ts">
import { getCaptcha } from '@/api/auth/auth';
import { Server } from '@/config/server';
import { onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';

const captcha = ref('')
const phone = ref('')
const seconds = ref(60);
const show = ref(0); 
let timer: ReturnType<typeof setTimeout> | undefined = undefined;
const sendCode = () => {
    seconds.value = 10;
    show.value = 1;
    timer = setInterval(() => {
        //TODO
        seconds.value -= 1;
        if(seconds.value === 0){
            clearInterval(timer);
			timer = undefined;
            show.value = 2;
        }
    }, 1000);
}

onShow(() => {
})

const setCaptcha = () =>{
    getCaptcha().then(res => {
      captcha.value = res.data.base64;
    })
    //TODO: 获取验证码
}
</script>

<template>
    <view class="body">
        <u-text size="32" text="输入手机号码"></u-text>
        <u-input class="input"
            placeholder="请输入手机号码"
            v-model="phone"
        >
            <template #prefix>
                <view class="prefix">
                    <up-text
                        text="+86"
                        margin="0 3px 0 0"
                        type="tips"
                    ></up-text>
                    <u-icon name="arrow-down"></u-icon>
                </view>
            </template>
        </u-input>
        <u-input class="input"
            placeholder="请输入验证码"
            v-model="phone"
        >
            <template #suffix>
                <up-image :show-loading="true" :src="captcha" width="80px" height="20px" @click="setCaptcha()"></up-image>

                <!-- <view class="suffix"> -->
                    <!-- <u-text @click="sendCode()" v-if="show === 0" :text="'获取验证码'" type="primary"></u-text>
                    <u-text v-else-if="show === 1" :text="'重新发送'+seconds+'s'" type="primary"></u-text>
                    <u-text @click="sendCode()" v-else-if="show === 2" :text="'重新发送'" type="primary"></u-text> -->
                <!-- </view> -->
            </template>
        </u-input>
        <u-button type="primary" size="large">下一步</u-button>
    </view>
</template>

<style scoped lang="scss">
.body{
    padding: 50rpx;
    .input{
        margin-top: 50rpx;
        margin-bottom: 50rpx;
    }
}
.prefix{
    display: flex;
    flex-direction: row;
}
</style>