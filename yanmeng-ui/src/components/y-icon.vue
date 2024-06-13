<script setup lang="ts">
const props = defineProps<{
    name: string,
    size: number,
    color: string
}>()
</script>

<template>
    <view class="content" :style="{background: color}">
        <i :class="'custom-icon custom-icon-'+props.name" :style="{fontSize: props.size+'px'}"></i>
    </view>
</template>

<style lang="scss" scoped>
.content{
    display: flex;
    justify-content: center;
    align-items: center;
}
</style>