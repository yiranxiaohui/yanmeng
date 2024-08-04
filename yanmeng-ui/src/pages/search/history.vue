<script setup lang="ts">
	import { emitEvent } from '@/utils/eventBus';
	
	defineProps<{
	    historyList: Array<{
	        id: number;
	        questionUrl?: string;
	        answer: string;
	        question: string;
	        createTime: string;
	    }>
	}>();
	
	function onCellClick(item: any) {
		if (item.questionUrl) {
			emitEvent('imageClicked', item);
		} else {
			emitEvent('messageClicked', item);
		}
	}
	
	const formatDate = (dateString: string) => {
	    const options: Intl.DateTimeFormatOptions = {
	        year: 'numeric',
	        month: '2-digit',
	        day: '2-digit',
	        hour: '2-digit',
	        minute: '2-digit',
	        second: '2-digit'
	    };
	    return new Date(dateString).toLocaleDateString('zh-CN', options);
	};
	
	function scrolltolower() {
		uni.showToast({
		    title: '已经到底了',
		    icon: 'none'
		});
	}
</script>

<template>
	<div>
		<div class="title">AI搜题历史记录</div>
		<div class="course">
			<up-list @scrolltolower="scrolltolower">
				<up-list-item v-for="(item, index) in historyList" :key="index">
					<up-cell @click="onCellClick(item)">
						<template #icon>
							<up-image
								mode="aspectFill"
								shape="square"
								radius="5px"
								width="35px"
								height="35px"
								v-if="item.questionUrl"
								:src="item.questionUrl"
							></up-image>
						</template>
						<template #title>
							<up-text :text="item.question" size="15"></up-text>
							<up-text :text="formatDate(item.createTime)" size="15"></up-text>
						</template>
					</up-cell>
				</up-list-item>
			</up-list>
		</div>
	</div>
</template>

<style>
	.title {
		margin: 2% 0;
		padding: 3%;
		min-width: 35vh;
		max-width: 40vh;
		text-align: center;
	}
</style>