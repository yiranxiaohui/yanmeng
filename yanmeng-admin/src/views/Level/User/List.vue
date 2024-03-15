<script setup lang="ts">
import { getUserListApi, updateUserInfoApi } from '@/api/user'
import { UserInfoType } from '@/api/user/types'
import { useI18n } from '@/hooks/web/useI18n'
import { onMounted, ref } from 'vue'
import { ElTable, ElTableColumn, ElButton, ElMessage } from 'element-plus'

defineOptions({
  name: 'List'
})

const { t } = useI18n()

const columns = ref([
  // {
  //   field: 'userId',
  //   label: t('user.userId')
  // },
  {
    field: 'username',
    label: t('user.username')
  },
  {
    field: 'nickname',
    label: t('user.nickname')
  },
  {
    field: 'sex',
    label: t('user.sex')
  },
  {
    field: 'avatar',
    label: t('user.avatar')
  },
  {
    field: 'phone',
    label: t('user.phone')
  },
  {
    field: 'email',
    label: t('user.email')
  },
  {
    field: 'status',
    label: t('user.status')
  },
  {
    field: 'role',
    label: t('user.role')
  }
])

const data = ref([] as UserInfoType[])

onMounted(() => {
  initData()
})

const initData = async () => {
  const res = await getUserListApi()
  if (res) {
    console.log(res)
    data.value = res.data
    console.log(data.value[0])
  }
}
const formLabelAlign = ref({} as UserInfoType)
const dialogVisible = ref(false)
const openDialog = (index: number) => {
  formLabelAlign.value = data.value[index]
  console.log(formLabelAlign.value)
  dialogVisible.value = true
}
const submit = () => {
  dialogVisible.value = false
  console.log(formLabelAlign.value)
  updateUserInfoApi(formLabelAlign.value).then((res) => {
    if (res) {
      initData()
    }
  })
}
</script>

<template>
  <el-dialog v-model="dialogVisible" :title="t('user.editUserInfo')" width="800">
    <el-form
      label-position="right"
      label-width="auto"
      :model="formLabelAlign"
      style="max-width: 600px"
    >
      <el-form-item v-for="(item, index) in columns" :label="item.label" :key="index">
        <el-input v-model="formLabelAlign[item.field]" />
      </el-form-item>
    </el-form>
    <el-row justify="center">
      <el-col :span="4">
        <el-button type="primary" @click="dialogVisible = false">{{ t('user.close') }}</el-button>
      </el-col>
      <el-col :span="4">
        <el-button type="primary" @click="submit()">{{ t('user.confirm') }}</el-button>
      </el-col>
    </el-row>
  </el-dialog>
  <el-table :data="data" style="width: 100%" border>
    <el-table-column
      v-for="(item, index) in columns"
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
