<script setup lang="ts">
import { getAuthInfo, login } from "@/api/auth/auth";
import type { AuthInfo, Login, LoginResult } from "@/api/auth/types";
import { ref } from "vue";
const loginData = ref({
    username: '',
    password: ''
} as Login);
const rules = ref({
    'username': {
        type: 'string',
        required: true,
        message: '请填写姓名',
        trigger: ['blur', 'change'],
    },
    'password': {
        type: 'string',
        required: true,
        message: '请填写密码',
        trigger: ['blur', 'change'],
    }
})
const submit = () => {
    login(loginData.value)
        .then((data) => {
            uni.setStorageSync('token', data as LoginResult);
            getAuthInfo()
                .then((data) => {
                    uni.setStorageSync('authInfo', data as AuthInfo);
                    uni.reLaunch({
                        url: "/pages/index/index"
                    })
                })
        })
}

const register = () => {
    uni.navigateTo({
        url: "/pages/my/register"
    })
}

</script>

<template>
    <view class="body">
        <up-form :model="loginData" :rules="rules" ref="form1" class="form" labelWidth="80px" labelAlign="center">
            <up-form-item label="用户名" prop="username" ref="item1">
                <up-input
                    placeholder="用户名"
                    v-model="loginData.username"
                    prefixIcon="/static/username.png"
                    prefixIconStyle="font-size: 22px;color: #909399"
                    shape="circle"
                ></up-input>
            </up-form-item>
            <up-form-item label="密码" prop="password">
                <up-input
                    placeholder="密码"
                    v-model="loginData.password"
                    prefixIcon="/static/password.png"
                    prefixIconStyle="font-size: 22px;color: #909399"
                    shape="circle"
                    :password="true"
                ></up-input>
            </up-form-item>
        </up-form>
        <!-- <u-row
            justify="center"
            customStyle="margin-bottom: 20px;margin-top: 60px;"
        >
            <u-col span="10">
                <up-input
                    placeholder="用户名"
                    v-model="loginData.username"
                    prefixIcon="/static/username.png"
                    prefixIconStyle="font-size: 22px;color: #909399"
                    shape="circle"
                ></up-input>        
            </u-col>
        </u-row>
        <u-row
            justify="center"
            customStyle="margin-bottom: 20px"
        >
            <u-col span="10">
                <up-input
                    placeholder="密码"
                    v-model="loginData.password"
                    prefixIcon="/static/password.png"
                    prefixIconStyle="font-size: 22px;color: #909399"
                    shape="circle"
                    :password="true"
                ></up-input>
            </u-col>
        </u-row> -->
        <up-row
            justify="center"
            customStyle="margin-bottom: 20px"
        >
            <up-col span="3">
                <up-button type="primary" text="登录" @click="submit()"></up-button>
            </up-col>
        </up-row>
        <view class="bottom">
            <up-text align="right" text="忘记密码"></up-text>
            <up-text align="center" text="|"></up-text>
            <up-text @click="register()" align="left" text="注册账号"></up-text>
        </view>
    </view>
</template>

<style lang="scss" scoped>
.body{
    .form {
        padding: 5%;
    }
    .bottom{
        display: flex;
        flex-direction: row;
    }
}
</style>