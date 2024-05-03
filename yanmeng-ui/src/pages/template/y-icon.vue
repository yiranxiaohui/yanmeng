<script setup lang="ts">
const props = defineProps<{
    name: string,
}>()
</script>

<template>
    <!-- <icon :class="'box custom-icon custom-icon-'+props.name" size="50"></icon> -->
    <i :class="'box custom-icon custom-icon-'+props.name"></i>
</template>

<style lang="scss" scoped>
.content{
    width: 100px;
    height: 100px;
}
</style>