<script setup lang="ts">
import { emitEvent } from '@/utils/eventBus';
import type { SearchHistory } from '@/api/ai/types';

defineProps<{
	historyList: SearchHistory[];
}>();

//点击历史记录
function onCellClick(item: any) {
	if (item.questionUrl) {
		emitEvent('imageClicked', item);
	} else {
		emitEvent('messageClicked', item);
	}
}

//滚动到底部
function scrollToLower() {
	uni.showToast({
		title: '已经到底了',
		icon: 'none'
	});
}
</script>

<template>
	<div>
		<div class="title">AI搜题历史记录</div>
		<div class="historyList">
			<up-list @scrolltolower="scrollToLower">
				<up-list-item v-for="(item, index) in historyList" :key="index">
					<up-cell @click="onCellClick(item)">
						<template #icon>
							<up-image mode="aspectFill" shape="square" radius="5px" width="35px" height="35px" v-if="item.questionUrl"
								:src="item.questionUrl"></up-image>
						</template>
						<template #title>
							<up-text :text="item.question" size="15"></up-text>
							<uni-dateformat :date="item.createTime"></uni-dateformat>
						</template>
					</up-cell>
				</up-list-item>
				<up-list-item :key="'spacer'" style="height: 50px;"></up-list-item>
			</up-list>
		</div>
	</div>
</template>

<style>
.title {
	margin: 2% 0;
	padding: 3%;
	text-align: center;
}
.historyList {
	min-width: 35vh;
	max-width: 40vh;
}
</style>