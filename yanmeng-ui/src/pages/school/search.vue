<script setup lang="ts">
import { ref } from 'vue';

const keyword = ref('')
const value = ref({
    value1: 1,
    value2: 2
})
const options1 = ref([
    {
        label: '所在地区',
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
const indexList = ref([])
</script>

<template>
    <view class="content">
        <view class="search">
            <up-search placeholder="搜索院校名称" v-model="keyword" :clearabled="true" :show-action="false"></up-search>
        </view>
        <u-dropdown :border-bottom="true">
            <u-dropdown-item v-model="value.value1" title="所在地区" :options="options1"></u-dropdown-item>
            <u-dropdown-item v-model="value.value2" title="院校属性" :options="options2"></u-dropdown-item>
            <u-dropdown-item v-model="value.value2" title="院校类型" :options="options2"></u-dropdown-item>
        </u-dropdown>
        <view>
            <up-list>
                <up-list-item
                    v-for="(item, index) in indexList"
                    :key="index"
                >
                    <up-cell
                        :title="`列表长度-${index + 1}`"
                    >
                        <!-- <template #icon>
                            <up-avatar
                                shape="square"
                                size="35"
                                :src="item.url"
                                customStyle="margin: -3px 5px -3px 0"
                            ></up-avatar>
                        </template> -->
                    </up-cell>
                </up-list-item>
            </up-list>
        </view>
    </view>
</template>

<style scoped lang="scss">
.content {
    display: flex;
    flex-direction: column;
    align-items: center;
    .search {
        padding-top: 3%;
        padding-bottom: 2%;
        width: 90%;
    }
}
</style>