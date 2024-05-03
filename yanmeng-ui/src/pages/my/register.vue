<script setup lang="ts">
import { getCaptcha, register } from '@/api/auth/auth';
import type { Captcha, RegisterInfo } from '@/api/auth/types';
import { onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';

const captcha = ref({} as Captcha)
const formData = ref({} as RegisterInfo);

onShow(() => {
    setCaptcha();
})

const setCaptcha = () =>{
    getCaptcha().then(data => {
        captcha.value = data as Captcha;
        console.log(formData.value)
    })
    //TODO: 获取验证码
}

const submit = () => {
    formData.value.captcha = captcha.value;
    //TODO: 验证验证码
    console.log(formData)
    //TODO: 提交注册信息
    register(formData.value)
        .then(i => {
            uni.navigateTo({
                url: '/pages/my/login'
            })
        });
}


</script>

<template>
    <view class="body">
        <u-form
				labelPosition="left"
				:model="formData"
                labelWidth="70"
                labelAlign="center"
		>
            <u-form-item label="用户名" prop="username" borderBottom ref="item1" :required="true">
				<u-input v-model="formData.username"></u-input>
			</u-form-item>
            <u-form-item label="密码" prop="password" borderBottom ref="item1" :required="true">
				<u-input v-model="formData.password" type="password"></u-input>
			</u-form-item>
			<u-form-item label="昵称" prop="nickname" borderBottom ref="item1" :required="true">
				<u-input v-model="formData.nickname"></u-input>
			</u-form-item>
            <u-form-item label="性别" prop="sex" borderBottom ref="item1">
				<u-input v-model="formData.sex"></u-input>
			</u-form-item>
            <u-form-item label="手机号" prop="phone">
                <u-input v-model="formData.phone" placeholder="请输入手机号码">
                    <template #prefix>
                        <view class="prefix">
                            <up-text text="+86" margin="0 3px 0 0" type="tips"></up-text>
                            <u-icon name="arrow-down"></u-icon>
                        </view>
                    </template>
                </u-input>
            </u-form-item>
            <u-form-item label="验证码" prop="captcha.captchaCode">
                <u-input v-model="captcha.captchaCode" placeholder="请输入验证码">
                    <template #suffix>
                        <up-image :show-loading="true" :src="captcha.captchaBase64" width="80px" height="24px" @click="setCaptcha()"></up-image>
                    </template>
                </u-input>
            </u-form-item>
		</u-form>
        <u-button type="primary" size="large" @click="submit()">下一步</u-button>
    </view>
</template>

<style scoped lang="scss">
.body{
    padding: 5%;
    // .input{
    //     margin-top: 5%;
    //     margin-bottom: 5%;
    // }
}
.prefix{
    display: flex;
    flex-direction: row;
}
</style>