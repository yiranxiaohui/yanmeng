<script setup lang="ts">
import { addCommunity } from '@/api/community';
import type { Community } from '@/api/community/types';
import { ref } from 'vue';

const src = ref('/static/logo.png')
const name = ref('')
const data = ref({
    name: ''
} as Community)

const cancal = () => {
    uni.navigateBack()
    // uni.navigateTo({
    //     url: '/pages/community/list'
    // });
}
const submit = () => {
    addCommunity(data.value)
        .then(() => {
            cancal()
        })
}
</script>

<template>
    <view class="body">
        <up-row>
            <up-col class="u-p-10 u-p-l-30" span="9" >
                <up-text text="取消" type="info" @click="cancal()"></up-text>
            </up-col>
            <up-col class="u-p-t-10 u-p-b-10 u-p-r-20" span="3" textAlign="right">
                <up-button @click="submit" class="button" type="success" text="下一步" size="mini" icon-color=""></up-button>
            </up-col>
        </up-row>
        <view class="content">
            <view >
                <up-image class="image" mode="aspectFill" :src="src"></up-image>
            </view>
            <view class="input">
                <up-input
                    placeholder="请输入社区名称"
                    border="surround"
                    v-model="data.name"
                    inputAlign="center"
                ></up-input>
            </view>
        </view>
    </view>
</template>

<style scoped lang="scss">
.body{
    padding-top: 8%;
}
.col {
    padding-left: 10px;
}
.button {
    border-radius: 30px;
}
.content{
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    margin-top: 5%;

    .input{
        display: flex;
        justify-content: center;
        margin-top: 10%;
        background-color: #fafafa;
        width: 80%;
        height: 55px;
    }
}
</style>@/api/community/community@/api/community