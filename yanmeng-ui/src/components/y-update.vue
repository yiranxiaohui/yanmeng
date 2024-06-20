<script lang="ts" setup>
import type { Version } from '@/api/version/type';
import { checkVersion, updateVersion } from '@/store/app';
import { onMounted, ref } from 'vue';

const props = defineProps({
    // showVersion: boolean,
    // versionInfo: Version,
	time: {
		type: Number,
		default: 2000
	}
});

// const showVersion = ref(props.showVersion);
const showVersion = ref(false);
const task = ref({} as UniApp.DownloadTask)
const progress = ref(0)
// const versionInfo = ref(props.versionInfo as Version)
const versionInfo = ref({} as Version)
const emits = defineEmits(['cancel']);

const cancel = () => {
	showVersion.value = false;
	if(task.value != null || task.value != undefined){
		task.value.abort();
	}
	progress.value = 0;
	task.value = {} as UniApp.DownloadTask;
}

const update = () => {
	updateVersion().then((res) => {
		task.value = res;
		task.value.onProgressUpdate((res) => {
			progress.value = res.progress;
		})
	})
}

const check = () => {
	const res = checkVersion(props.time);
	res.then((data) => {
		versionInfo.value = data;
		// 如果是最新版，则关闭下载窗口，否则打开下载窗口
		if(data.isLatest){
			showVersion.value = false;
			emits('cancel')
		}else{
			showVersion.value = true;
		}
	})
}

onMounted(() => {
	check()
})

</script>

<template>
    <view class="content">
        <up-popup mode="center" :round="10" :show="showVersion" @close="showVersion = false" @open="showVersion = true">
			<view class="popup">
				<view class="view">
					<view>
						<up-text text="版本" align="center"></up-text>
						<up-text :text="versionInfo.version" align="center"></up-text>
					</view>
					<view>
						<up-text text="更新内容" align="center"></up-text>
						<up-text :text="versionInfo.content" align="center"></up-text>
					</view>
					<up-text text="下载进度" align="center"></up-text>
					<up-line-progress :percentage="progress"></up-line-progress>
					<view class="buttonView">
						<up-button class="button" @click="cancel" type="primary" text="取消"></up-button>
						<up-button class="button" @click="update" type="primary" text="更新"></up-button>
					</view>
				</view>
			</view>
		</up-popup>
    </view>
</template>

<style scoped lang="scss">
.content {
	.popup {
		width: 70vw;
		display: flex;
		flex-direction: column;
		.view {
			margin: 10%;
			.buttonView {
				display: flex;
				flex-direction: row;
				padding-top: 10%;
				.button {
					margin: 5%;
				}
			}
		}
	}
}
</style>