<script setup lang="ts">
import { ref } from 'vue';
import { getUserInfo, setUserSex } from "@/api/user/user";
import type { User } from "@/api/user/types";
import { onShow } from "@dcloudio/uni-app";
import { uploadAvatar } from '@/api/upload/upload';
import { logout } from '@/api/auth/auth';

const user = ref({} as User)
const sheetShow = ref(false)
const list = ref([
    {name: '拍照'},
    {name: '从相册选择'},
])
const sexList = ref([
    {name: '男'},
    {name: '女'}
])
const pre = ref([
	{name: 'nickname', value: '姓名'},
]);
const modelShow = ref(false)
const modelContent = ref('确认退出？')
const sexShow = ref(false)

onShow(() => {
    init()
})

const init = () => {
    getUserInfo()
        .then((data) => {
            user.value = data as User;
        })
    sexShow.value = false;
}

const selectClick = (index: { name: string; }) => {
    if(index.name === list.value[1].name){
        uni.chooseImage({
            count: 1, //默认9
            sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
            sourceType: ['album'], //从相册选择
            success: function (res) {
                uploadAvatar(res.tempFilePaths[0])
            }
        });
    }
}
const setSchool = () => {
    uni.navigateTo({
        url: '/pages/school/list?userId='+user.value.id
    })
}

const showSex = () => {
    sexShow.value = true;
}
const selectSex = (sex : {name: string}) => {
    setUserSex(sex.name)
        .then(() => {
            init()
        })
}

const modelConfirm = () => {
    logout()
}

const toEdit = (index : number) => {
    uni.navigateTo({
        url: '/pages/my/edit?index='+index
    })
}
</script>

<template>
    <view class="content">
        <view class="u-flex u-flex-around u-p-t-30 u-p-l-30 u-p-r-20 u-p-b-30">
            <u-avatar :src="user.avatar" :size="80" @click="sheetShow=true"></u-avatar>
        </view>
        <view class="u-flex-around u-p-t-30 u-p-l-30 u-p-r-20 u-p-b-30">
            <u-cell @click="toEdit(0)" title="昵称" :value="user.nickname" :isLink="true" arrow-direction="right"></u-cell>
            <u-cell @click="toEdit(1)" title="手机号" :value="user.phone" :isLink="true" arrow-direction="right"></u-cell>
            <u-cell @click="showSex" title="性别" :value="user.sex" :isLink="true" arrow-direction="right"></u-cell>
            <u-cell @click="setSchool" title="学校" :value="user.school" :isLink="true" arrow-direction="right"></u-cell>
        </view>
        <view class="u-flex u-flex-direction u-flex-around u-p-l-30 u-p-r-30 u-p-b-30">
            <up-button type="error" :plain="true" text="退出登录" @click="modelShow = true"></up-button>
        </view>
        <u-action-sheet :actions="list" :show="sheetShow" 
            :closeOnClickOverlay="true" :closeOnClickAction="true" 
            :cancelText="'取消'"
            @select="selectClick" @close="sheetShow = false"></u-action-sheet>
        <view >
            <u-modal 
                :show="modelShow" @confirm="modelConfirm()"
                :showCancelButton="true" @cancel="modelShow = false"
                :closeOnClickOverlay="true" @close="modelShow = false">
                <view class="u-flex u-flex-around">{{ modelContent }}</view>
            </u-modal>
        </view>
        <up-action-sheet @select="selectSex" :actions="sexList" :show="sexShow" :closeOnClickOverlay="true" @close="sexShow = false"></up-action-sheet>
    </view>
</template>

<style scoped lang="scss">
page{
  background-color: whitesmoke;
  height: 100%;
}
.content {
    background-color: white;
    border-radius: 15px;
    margin: 3%;
}
</style>