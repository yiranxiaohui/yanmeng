<!-- <script setup lang="ts">
import { ref } from 'vue';

const list = ref([
    {name: '拍照'},
    {name: '从相册选择'},
])
const selectClick = (index: { name: string; }) => {
    if(index.name === list.value[1].name){
        uni.chooseImage({
            count: 1, //默认9
            sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
            sourceType: ['album'], //从相册选择
            success: function (res) {
                const files = res.tempFiles as File[];
                let file = files[0];
                uploadAvatar(file)
            }
        });
    }
}
const sheetShow = ref(false)

</script>

<template>
    <view class="u-flex u-flex-around u-p-t-30 u-p-l-30 u-p-r-20 u-p-b-30">
        <u-avatar :src="formData.avatar" :size="80" @click="sheetShow=true"></u-avatar>
    </view>
    <u-action-sheet :actions="list" :show="sheetShow" 
		:closeOnClickOverlay="true" :closeOnClickAction="true" 
        :cancelText="'取消'"
		@select="selectClick" @close="sheetShow = false"></u-action-sheet>
</template>

<style scoped lang="scss">

</style> -->