<script setup lang="ts">
const props = defineProps<{
    color: string,
    text: string,
    textSpan: number
}>()
</script>

<template>
    <view>
        <u-row justify="center">
            <u-col span="2">
                <view class="box" :style="{background: props.color}"></view>
            </u-col>
            <u-col :span="props.textSpan">
                <up-text type="info" :text="props.text"></up-text>
            </u-col>
        </u-row>
    </view>
</template>

<style lang="scss" scoped>
.box{
    height: 10px;
    width: 10px;
}
</style>