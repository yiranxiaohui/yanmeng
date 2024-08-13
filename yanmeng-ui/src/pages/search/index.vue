<script setup lang="ts">
import { computed, onMounted, ref, watch } from 'vue';
import { onEvent } from '@/utils/eventBus';
import history from './history.vue';
import { sendSearchMessage, getSearchMessage } from '@/api/ai';
import type { SearchHistory } from '@/api/ai/types';
import { onLoad } from '@dcloudio/uni-app';
import UaMarkdown from "@/components/ua-markdown/ua-markdown.vue";
import { ip } from "@/config/server";
import type { AuthInfo } from '@/api/auth/types';

const input = ref('');
const inputHistory = ref('');
const output = ref('');
const historyList = ref<SearchHistory[]>([]);
const createTime = ref('');
const loading = ref(false);
const writing = ref(false);
const ending = ref(false);
const show = ref(false);
const iconSrc = computed(() => {
	return input.value.trim() ? '/static/search/send-active.png' : '/static/search/send.png';
});

//加载历史记录
onLoad(async () => {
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
	const res = await getSearchMessage();
	historyList.value = (res as SearchHistory[])
		.filter((item: SearchHistory) => item.answer && item.question)
		.reverse();
}

//发送搜索请求
function handleInputSubmit() {
  output.value = '';
  ending.value = false;
  loading.value = true;
  createTime.value = '';
  inputHistory.value = input.value;
  const authInfo = uni.getStorageSync('authInfo') as AuthInfo;
  var socketTask = uni.connectSocket({
    url: 'ws://' + ip + '/chat/websocket/' + authInfo.userId,
    complete: ()=> {},
    fail: () => {
      console.log('连接失败');
    }
  });
  socketTask.onOpen(function (res) {
    sendSearchMessage(input.value);
    input.value = '';
  })
  socketTask.onMessage(function (res) {
    if(res.data === 'END'){
      socketTask.close({});
      writing.value = false;
      ending.value = true;
    }else if(res.data === 'START'){
    }else{
      output.value += res.data;
      if (output.value) {
        loading.value = false;
        writing.value = true;
      }
    }
  })
  socketTask.onError(function (res) {
    console.log('WebSocket连接打开失败，请检查！');
  });
}

//点击发送按钮
function onIconClick() {
	if (input.value.trim()) {
		handleInputSubmit();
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
	onEvent('messageClicked', handleItemClicked);
});

//点击历史记录
function handleItemClicked(item: any) {
	show.value = false;
  loading.value = false;
  writing.value = false;
	ending.value = true;
	input.value = item.question;
	inputHistory.value = item.question;
	createTime.value = item.createTime;
	output.value = item.answer;
}
</script>

<template>
	<view class="content">
		<div class="slogan">
			消除繁琐 直达结果
		</div>
		<div class="userRequest">
			<textarea v-model="input" placeholder="请输入，Enter键发送，Shift+Enter键换行" @keydown.enter="handleInputSubmit"
				maxlength="1000"></textarea>
			<div class="iconContainer">
				<up-icon :size="30" :name="iconSrc" @click="onIconClick"></up-icon>
			</div>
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
      <div v-if="ending && createTime" class="state">创建时间：
        <uni-dateformat :date="createTime"></uni-dateformat>
      </div>
			<div v-show="writing || ending" class="response">
				<up-text :text="inputHistory"></up-text>
				<up-divider :dot="true" lineColor="#409eff"></up-divider>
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
	</view>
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

	.slogan {
		margin: 2% 0;
		padding: 3%;
		font-size: 20px;
		font-weight: bold;
		color: #A3A3A3;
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

		.iconContainer {
			display: flex;
			justify-content: flex-end;
			width: 100%;
		}
	}

	.response {
		background-color: #fff;
		margin: 10px 3% 3%;
		width: calc(100% - 10%);
		padding: 20px 2% 2%;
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
