<script setup lang="ts">
import { onLoad } from '@dcloudio/uni-app';
import { uploadImage } from '@/api/upload/upload';
import { onEvent } from '@/utils/eventBus';
import { sendSearchImage, getSearchImage } from '@/api/ai';
import type { SearchHistory } from '@/api/ai/types';
import history from './history.vue';
import type { SearchImage } from '@/api/ai/types';
import { onMounted, ref, watch } from 'vue';
import UaMarkdown from "@/components/ua-markdown/ua-markdown.vue";

const imageSrc = ref('');
const input = ref({ questionUrl: '', prompt: '' } as SearchImage);
const output = ref('');
const historyList = ref<SearchHistory[]>([]);
const createTime = ref('');
const loading = ref(false);
const writing = ref(false);
const ending = ref(false);
const show = ref(false);

//加载历史记录
onLoad(async () => {
	openCamera();
	await getHistoryList();
});

//监听历史记录
watch(show, async (newVal) => {
	if (newVal) {
		await getHistoryList();
	}
});

//获取历史记录
async function getHistoryList() {
	const res = await getSearchImage();
	historyList.value = (res as SearchHistory[])
		.filter((item: SearchHistory) => item.answer && item.question)
		.reverse();
}

//图片先存本地
function openCamera() {
	uni.chooseImage({
		count: 1,
		sourceType: ['camera', 'album'],
		success: (res) => {
			imageSrc.value = res.tempFilePaths[0];
		},
		fail: (err) => {
			console.error('Error:', err);
		}
	});
}

//处理图片提交
async function handleImageSubmit() {
	if (imageSrc.value) {
		try {
			output.value = '';
			ending.value = false;
			loading.value = true;
			if (imageSrc.value.startsWith('https://yanmengoss.oss-cn-shenzhen.aliyuncs.com')) {
				// 历史记录有了就不重复上传了
				input.value.questionUrl = imageSrc.value;
			} else {
				// 上传图片
				const result = await uploadImage(imageSrc.value);
				input.value.questionUrl = result as string;
				imageSrc.value = input.value.questionUrl
			}
			if (input.value.questionUrl) {
				createTime.value = '';
				await handleInputSubmit();
			} else {
				await uni.showToast({
					title: '上传图片失败，请重试',
					icon: 'none'
				});
				loading.value = false;
			}
		} catch (error) {
			console.error('图片上传出错:', error);
		}
	}
}

//发送搜索请求
async function handleInputSubmit() {
	try {
		// const reader = await sendSearchImage(input.value);
		// if (reader) {
		// 	while (true) {
		// 		const { value, done } = await reader.read();
		// 		if (done) {
		// 			writing.value = false;
		// 			if (output.value.trim()) {
		// 				ending.value = true;
		// 			}
		// 			break;
		// 		} else {
		// 			const chunk = new TextDecoder().decode(value);
		// 			let lines = chunk.split('\n');
		// 			let skipNextLine = false;
		// 			for (let i = 0; i < lines.length; i++) {
		// 				if (skipNextLine) {
		// 					skipNextLine = false;
		// 					continue;
		// 				}
		// 				if (lines[i].startsWith('data:') && i + 1 < lines.length && lines[i + 1].startsWith('data:')) {
		// 					output.value += lines[i].slice(5) + '  \n';
		// 					skipNextLine = true;
		// 				} else {
		// 					output.value += lines[i].replace('data:', '');
		// 				}
		// 			}
		// 			if (output.value) {
		// 				loading.value = false;
		// 				writing.value = true;
		// 			}
		// 		}
		// 	}
		// }
		const res = await sendSearchImage(input.value);
		if (res) {
		    let lines = res.split('\n');
		    let skipNextLine = false;
			
		    const processLine = (i: number) => {
		        if (i >= lines.length) {
		            writing.value = false;
		            if (output.value.trim()) {
		                ending.value = true;
		            }
		            return;
		        }
		        if (skipNextLine) {
		            skipNextLine = false;
		            setTimeout(() => processLine(i + 1), 100);
		            return;
		        }
		        if (lines[i].startsWith('data:') && i + 1 < lines.length && lines[i + 1].startsWith('data:')) {
		            output.value += lines[i].slice(5) + '  \n';
		            skipNextLine = true;
		        } else {
		            output.value += lines[i].replace('data:', '');
		        }
		
		        if (output.value) {
		            loading.value = false;
		            writing.value = true;
		        }
		        setTimeout(() => processLine(i + 1), 10);
		    };
		    processLine(0);
		}
	} catch (error) {
		console.error('Error:', error);
	}
}

//点击历史记录
function open() {
	show.value = true;
}

//关闭历史记录
function close() {
	show.value = false;
}

//监听历史记录点击
onMounted(() => {
	onEvent('imageClicked', handleItemClicked);
});

//格式化时间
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

//点击历史记录
function handleItemClicked(item: any) {
	show.value = false;
	ending.value = true;
	imageSrc.value = item.questionUrl;
	input.value.prompt = item.question;
	createTime.value = item.createTime;
	output.value = item.answer;
}
</script>

<template>
	<div class="content">
		<div class="selectImage" @click="openCamera" v-if="!imageSrc">
			<up-icon class="plus" name="plus" color="#2979ff" size="40"></up-icon>
		</div>
		<up-image class="image" v-if="imageSrc" :src="imageSrc" height="200px" mode="aspectFit">
			<template v-slot:loading>
				<up-loading-icon color="#2979ff"></up-loading-icon>
			</template>
		</up-image>
		<div class="userRequest">
			<textarea v-model="input.prompt" placeholder="输入提示词，Enter键发送，Shift+Enter键换行(选填)"
				@keydown.enter="handleInputSubmit" maxlength="1000"></textarea>
		</div>
		<div class="operate" v-if="imageSrc">
			<up-button class="button" :disabled="loading" :loading="loading" loadingText="加载中"
				@click="openCamera">重新选择</up-button>
			<up-button class="button" type="primary" :disabled="loading" :loading="loading" loadingText="加载中"
				@click="handleImageSubmit">开始搜题</up-button>
		</div>
		<div class="aiResponse">
			<div v-if="loading" class="load">
				<span></span>
				<span></span>
				<span></span>
				<span></span>
			</div>
			<div v-if="loading" class="state">正在努力为您搜索中...</div>
			<div v-if="writing" class="state">回答中...</div>
			<div v-if="ending && !createTime" class="state">已完成</div>
			<div v-if="ending && createTime" class="state">创建时间：{{ formatDate(createTime) }}</div>
			<div v-show="writing || ending" class="response">
				<ua-markdown :source="output" />
			</div>
		</div>
		<div class="history">
			<button @click="open">
				<span>历史记录</span>
			</button>
		</div>
		<up-popup :show="show" mode="right" @close="close" @open="open" closeable>
			<history :historyList="historyList" />
		</up-popup>
	</div>
</template>

<style scoped lang="scss">
.content {
	position: relative;
	width: 100%;
	height: calc(100vh - 44px + env(safe-area-inset-top));
	background-image: url('@/static/search/background.png');
	background-size: 140% 110%;
	background-attachment: fixed;
	display: flex;
	flex-direction: column;
	padding: 2%;
	box-sizing: border-box;

	.selectImage {
		border: 2px dashed #409eff;
		border-radius: 10px;
		margin: 5% auto;
		width: 90%;
		height: 200px;
		display: flex;
		justify-content: center;
		align-items: center;
	}

	.image {
		margin: 0 auto;
		border: 2px solid #ddd;
	}

	.operate {
		display: flex;
		justify-content: space-around;
		margin-top: 10px;

		.button {
			margin: 0 5%;
		}
	}

	.userRequest {
		background-color: #fff;
		border: 1px solid #ddd;
		box-shadow: 0 0 20px rgba(0, 0, 0, 0.1);
		border-radius: 10px;
		width: calc(100% - 10%);
		margin: 3%;
		padding: 2%;

		textarea {
			width: 100%;
			height: 100px;
			font-size: 16px;
			margin-bottom: 5px;
		}
	}

	.response {
		background-color: #fff;
		margin: 3%;
		margin-top: 10px;
		width: calc(100% - 10%);
		padding: 2%;
		padding-top: 20px;
		border: 1px solid #ddd;
		box-shadow: 0 0 20px rgba(0, 0, 0, 0.1);
		border-radius: 10px;
	}

	.state {
		text-align: center;
		color: #409eff;
	}

	.load {
		--gap: 10px;
		--clr: #409eff;
		--height: 25px;
		width: 100px;
		height: 50px;
		margin: 0 auto;
		display: flex;
		align-items: center;
		justify-content: center;
		gap: var(--gap);
	}

	.load span {
		background: var(--clr);
		width: 6px;
		height: var(--height);
		animation: grow 1s ease-in-out infinite;
	}

	.load span:nth-child(2) {
		animation: grow 1s ease-in-out 0.15s infinite;
	}

	.load span:nth-child(3) {
		animation: grow 1s ease-in-out 0.3s infinite;
	}

	.load span:nth-child(4) {
		animation: grow 1s ease-in-out 0.475s infinite;
	}

	@keyframes grow {

		0%,
		100% {
			transform: scaleY(1);
		}

		50% {
			transform: scaleY(1.8);
		}
	}

	.history {
		position: fixed;
		top: 10%;
		right: -2%;
		display: flex;

		button {
			height: 12vh;
			width: 4vh;
			background-color: #409eff;
			color: white;
			border: none;
			border-radius: 10px;
			padding: 5px 10px;
			display: flex;
			justify-content: center;
			align-items: center;

			span {
				font-size: 15px;
				writing-mode: vertical-rl;
				margin-right: 5px;
			}
		}
	}
}
</style>