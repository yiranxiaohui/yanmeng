<script setup lang="ts">
import { ref } from 'vue';

const value = ref({
    value1: 1,
    value2: 2
})
const options1 = ref([
    {
        label: '默认排序',
        value: 1
    },
    {
        label: '默认排序',
        value: 2
    }
])
const options2 = ref([{
    label: '默认排序',
    value: 1
}])
</script>

<template>
    <view class="body">
        <view class="content">
            <u-dropdown :border-bottom="true">
                <u-dropdown-item v-model="value.value1" title="距离" :options="options1"></u-dropdown-item>
                <u-dropdown-item v-model="value.value2" title="温度" :options="options2"></u-dropdown-item>
            </u-dropdown>
        </view>
    </view>
</template>

<style scoped lang="scss">
.content {

}
</style>