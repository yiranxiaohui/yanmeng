<script setup lang="ts">
import { setNickname, setPhone } from '@/api/user/user';
import { onLoad, onShow } from '@dcloudio/uni-app';
import { ref } from 'vue';

const data = ref([
    {title: '设置昵称', hint: '请输入昵称'},
    {title: '设置手机号', hint: '请输入手机号'}
])
const index = ref(0)
const value = ref('')

onLoad((msg) => {
    index.value = (msg as {index: number})?.index
})
const back = () => {
    uni.navigateBack()
}
onShow(() => {
    init()
})
const init = () => {

}

const sava = () => {
    console.log(index.value)
    console.log(value.value)
    if(index.value == 0){
        setNickname(value.value)
            .then(() => {
                back()
            })
    }else if(index.value == 1){
        setPhone(value.value)
            .then(() => {
                back()
            })
    }
}
</script>

<template>
    <view class="content">
        <view class="head">
            <view class="navbar">
                <up-icon @click="back" name="arrow-left" size="28"></up-icon>
                <up-text class="center" :text="data.at(index)?.title" align="center"></up-text>
                <up-text @click="sava()" text="保存" align="right"></up-text>
            </view>
        </view>
        <view class="body">
            <up-input class="input" v-model="value" :placeholder="data.at(index)?.hint" border="none" clearable></up-input>
        </view>
    </view>
</template>

<style scoped lang="scss">
page{
    width: 100%;
    background-color: rgba(0, 0, 0, 0.020);
}
.content{
    display: flex;
    flex-direction: column;
    .head {
        width: 100%;
        background-color: white;
        width: 100%;
        .navbar {
            padding: 3%;
            display: flex;
            flex-direction: row;
            .center {
                flex-grow: 8
            }
        }
    }
    .body {
        margin-top: 3%;
        background-color: white;
        .input {
            height: 50px;
        }
    }
}
</style>