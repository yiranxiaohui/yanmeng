<script setup lang="ts">
import { login } from "@/api/auth/auth";
import { ref } from "vue";
const username = ref("");
const password = ref("");
const submit = () => {
    login(username.value, password.value)
        .then((myResult) => {
            if(myResult.code == 200){
                uni.setStorageSync('token', myResult.data);
                uni.navigateBack({
                    delta: 1,
                })
            }
        })
}
</script>

<template>
    <view>
        <u-row
            justify="center"
            customStyle="margin-bottom: 20px;margin-top: 60px;"
        >
            <u-col span="10">
                <up-input
                    placeholder="用户名"
                    v-model="username"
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
                    v-model="password"
                    prefixIcon="/static/password.png"
                    prefixIconStyle="font-size: 22px;color: #909399"
                    shape="circle"
                    :password="true"
                ></up-input>
            </u-col>
        </u-row>
        <u-row
            justify="center"
            customStyle="margin-bottom: 20px"
        >
            <u-col span="3">
                <u-button type="primary" text="登录" @click="submit()"></u-button>
            </u-col>
        </u-row>
    </view>
</template>

<style lang="scss" scoped>

</style>