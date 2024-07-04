<script setup lang="ts">

defineProps({
    color: {
        type: String,
        default: 'rgba(113, 116, 116, 0.089)'
    }
})

</script>

<template>
    <view>
        <view class="follow-content" :style="{backgroundColor: color}">
            <up-icon class="icon" name="plus"></up-icon>
            <up-text text="关注"></up-text>
        </view>
    </view>
</template>

<style scoped lang="scss">
.follow-content {
    border-radius: 20px;
    padding: 2%;
    background-color: rgba(113, 116, 116, 0.089);
    display: flex;
    justify-content: center;
    height: 70%;
    .icon {
        padding-right: 8%;
        padding-left: 8%;
    }
}
</style>