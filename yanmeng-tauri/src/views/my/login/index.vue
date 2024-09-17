<script setup lang="ts">
import { ref } from 'vue';

const auth = ref({
    username: '',
    password: ''
})

const onSubmit = (values: { username: string, password: string}) => {
    console.log(values);
    console.log(auth.value);
}

</script>

<template>
    <div class="container">
        <div class="image">
            <VanImage src="/tauri.svg" width="100" height="100"></VanImage>
        </div>
        <div class="text">
            <h2 >账号密码登录</h2>
        </div>
        <van-form style="width: 90%;" @submit="onSubmit">
            <van-cell-group inset>
                <van-field
                    v-model="auth.username"
                    name="username"
                    label="用户名"
                    placeholder="用户名"
                    :rules="[{ required: true, message: '请填写用户名' }]"
                />
                <van-field
                    v-model="auth.password"
                    type="password"
                    name="password"
                    label="密码"
                    placeholder="密码"
                    :rules="[{ required: true, message: '请填写密码' }]"
                />
            </van-cell-group>
            <div style="margin: 16px;">
                <van-button round block type="primary" native-type="submit">
                登录
                </van-button>
            </div>
        </van-form>
    </div>
</template>

<style lang="scss" scoped>
.container {
    display: flex;
    flex-direction: column;
    align-items: center;
    height: 100%;
    width: 100%;
    .text {
        width: 90%;
        display: flex;
        margin-left: 10%;
    }
    .image {
        padding: 10%;
    }
}
</style>