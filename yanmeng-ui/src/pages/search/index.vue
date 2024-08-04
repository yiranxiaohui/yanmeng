<script setup lang="ts">
import { computed, onMounted, ref, watch } from 'vue';
import { onEvent } from '@/utils/eventBus';
import history from './history.vue';
import { sendSearchMessage,getSearchMessage } from '@/api/ai';
import { onLoad } from '@dcloudio/uni-app';

const input = ref('');
const inputHistory = ref('');
const output = ref('');
const historyList = ref([]);
const createTime = ref('');
const loading = ref(false);
const writing = ref(false);
const ending = ref(false);
const show = ref(false);
const iconSrc = computed(() => {
    return input.value.trim() ? '/static/search/send-active.png' : '/static/search/send.png';
});

onLoad(async () => {
  await getHistoryList();
});

watch(show, async (newVal) => {
    if (newVal) {
		await getHistoryList();
	}
});

async function getHistoryList() {
	const res = await getSearchMessage();
	historyList.value = res.filter((item: any) => item.answer && item.question).reverse();;
}

async function handleInputSubmit() {
    output.value = '';
    ending.value = false;
    loading.value = true;
	createTime.value = '';
	inputHistory.value = input.value;
    if (input.value.trim()) {
        try {
			// input.value = '';
            const reader = await sendSearchMessage(inputHistory.value);
            if (reader) {
                while (true) {
                    const { value, done } = await reader.read();
                    if (done) {
                        writing.value = false;
                        if (output.value.trim()) {
                            ending.value = true;
                        }
                        break;
                    } else {
                        const chunk = new TextDecoder().decode(value);
                        let lines = chunk.split('\n');
						let skipNextLine = false;
						for (let i = 0; i < lines.length; i++) {
						    if (skipNextLine) {
						        skipNextLine = false;
						        continue;
						    }
						    if (lines[i].startsWith('data:') && i + 1 < lines.length && lines[i + 1].startsWith('data:')) {
						        output.value += lines[i].slice(5) + '  \n';
						        skipNextLine = true;
						    } else {
						        output.value += lines[i].replace('data:', '');
						    }
						}
						if (output.value) {
						    loading.value = false;
						    writing.value = true;
						}
                    }
                }
            }
        } catch (error) {
            console.error('Error:', error);
        }
    }
}

function onIconClick() {
    if (input.value.trim()) {
        handleInputSubmit();
    }
}

function open() {  
	show.value = true;
}  
  
function close() {
	show.value = false;
}

onMounted(() => {
    onEvent('messageClicked', handleItemClicked);
});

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

function handleItemClicked(item: any) {
	show.value = false;
	ending.value = true;
	input.value = item.question;
	inputHistory.value = item.question;
	createTime.value = item.createTime;
	output.value = item.answer;
}
</script>

<template>
    <view class="content">
        <div class="title">
            消除繁琐 直达结果
        </div>
		<div class="userRequest">
			<textarea 
				v-model="input" 
				placeholder="请输入，Enter键发送，Shift+Enter键换行" 
				@keydown.enter="handleInputSubmit"
				maxlength="1000"
			></textarea>
			<div class="iconContainer">
				<up-icon 
					:size="30" 
					:name="iconSrc" 
					@click="onIconClick"
				></up-icon>
			</div>
		</div>
		<div class="aiResponse">
			<div v-if="loading"  class="load">
			  <span></span>
			  <span></span>
			  <span></span>
			  <span></span>
			</div>
			<div v-if="loading" class="state">正在努力为您搜索中...</div>
			<div v-if="writing" class="state">回答中...</div>
			<div v-if="ending && !createTime" class="state">已完成</div>
			<div v-if="ending && createTime" class="state">创建时间：{{ formatDate(createTime) }}</div>
			<div v-show="writing||ending" class="response">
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
    // background-position: center;
    display: flex;
    flex-direction: column;
    padding: 2%;
    box-sizing: border-box;
    .title {
        padding: 3%;
        font-size: 20px;
        font-weight: bold;
        color: #A3A3A3;
        // text-align: center;
    }
	.userRequest {
		background-color: #fff;
		border: 1px solid #ddd;
		box-shadow: 0 0 20px rgba(0,0,0,0.1);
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
		margin: 3%;
		margin-top: 10px;
		width: calc(100% - 10%);
		padding: 2%;
		padding-top: 20px;
		border: 1px solid #ddd;
		box-shadow: 0 0 20px rgba(0,0,0,0.1);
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
	 0%,100% {
	  transform: scaleY(1);
	 }
	 50% {
	  transform: scaleY(1.8);
	 }
	}
	.history  {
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
