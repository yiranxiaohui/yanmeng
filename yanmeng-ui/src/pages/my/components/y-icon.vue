<script setup lang="ts">
const props = defineProps({
    name: {
        type: String
    },
    size: {
        type: Number
    },
    color: {
        type: Number
    },
    text: {
        type: String
    }
})
</script>

<template>
    <view class="icon-content" :style="{background: color}">
        <view>
            <i :class="'custom-icon custom-icon-'+props.name" :style="{fontSize: props.size+'px'}"></i>
        </view>
        <view>
            <up-text :text="text"></up-text>
        </view>
    </view>
</template>

<style lang="scss" scoped>
.icon-content {
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    padding: 2%;
}
</style>