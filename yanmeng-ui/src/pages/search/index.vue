<script setup lang="ts">
import { Server } from '@/config/server';
import { computed, ref } from 'vue';

const input = ref('');
const inputHistory = ref('');
const output = ref('');
const loading = ref(false);
const writing = ref(false);
const ending = ref(false);
const iconSrc = computed(() => {
    return input.value.trim() ? '/static/search/send-active.png' : '/static/search/send.png';
});

async function handleInputSubmit() {
	output.value = '';
	loading.value = true;
    if (input.value.trim()) {
		fetch(Server+'/ai/search', {
		    method: 'POST',
		    headers: {
		      'Content-Type': 'application/json',
		    },
		    body: JSON.stringify({
		      userInput: input.value,
		    }),
		})
		.then(async (response) => {
			inputHistory.value = input.value;
			input.value = '';
		    const reader = response.body?.getReader();
			if(reader != undefined) {
				while (true) {
					const { value, done } = await reader.read();
					if (done) {
						writing.value = false;
						ending.value = true;
						break;
					} else {
						const chunk = new TextDecoder().decode(value);
						const lines = chunk.split('\n');
						lines.forEach(line => {
							if (line.startsWith('data:')) {
								const content = line.slice(5).trim();
								output.value += content;
								if (output.value.trim()) {
									loading.value = false;
									writing.value = true;
								}
							}
						});
					}
		      	}
			}
		})
		.catch((error) => {
			console.error('Error:', error);
		})
    }
}

function onIconClick() {
    if (input.value.trim()) {
        handleInputSubmit();
    }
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
			<div v-if="ending" class="state">已完成</div>
			<div v-show="writing||ending" class="response">
				<up-text :text="inputHistory"></up-text>
				<up-divider :dot="true" lineColor="#409eff"></up-divider>
				<ua-markdown :source="output" />
			</div>
		</div>
    </view>
</template>


<style scoped lang="scss">
.content {
    position: relative;
    width: 100%;
    height: 800px;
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
}
</style>
