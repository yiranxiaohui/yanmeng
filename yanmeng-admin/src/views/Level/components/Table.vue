<script setup lang="ts">
import { ref } from 'vue'
import { useI18n } from '@/hooks/web/useI18n'
const { t } = useI18n()

interface Props {
  data: any[]
  colums: any[]
}

const props = withDefaults(defineProps<Props>(), {
  data: () => [],
  colums: () => []
})
const openDialog = (index: number) => {
  console.log('打开弹窗')
}
</script>

<template>
  <el-table :data="props.data" style="width: 100%" border>
    <el-table-column
      v-for="(item, index) in props.colums"
      :key="index"
      :prop="item.field"
      :label="item.label"
      :show-overflow-tooltip="true"
    />
    <el-table-column :label="t('user.operation')">
      <template #default="column">
        <el-button type="primary" @click="openDialog(column.$index)">{{
          t('user.edit')
        }}</el-button>
      </template>
    </el-table-column>
  </el-table>
</template>

<style scoped></style>
