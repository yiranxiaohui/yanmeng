<script setup lang="ts">

defineProps({
    color: {
        type: String,
        default: '1px solid aqua;'
    }
})

</script>

<template>
    <view>
        <view class="follow-content" :style="{border: color}">
            <up-icon class="icon" name="plus"></up-icon>
            <up-text text="关注"></up-text>
        </view>
    </view>
</template>

<style scoped lang="scss">
.follow-content {
    border-radius: 20px;
    padding: 2%;
    display: flex;
    justify-content: center;
    height: 70%;
    .icon {
        padding-right: 8%;
        padding-left: 8%;
    }
}
</style>