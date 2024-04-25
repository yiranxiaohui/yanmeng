<script lang="ts" setup>
import { onLoad, onShow } from '@dcloudio/uni-app';
import { getQuestionList, saveQuestionError } from '@/api/question/question'
import { ref } from 'vue';
import type { Option, Question, Subject, ViewCss } from '@/api/question/types';

const isLoading = ref(true)
const question = ref([] as Question[]);
const page = ref(1)
const optionText = ['A', 'B', 'C', 'D', 'E', 'F']
const optionData = ref([] as Option[])
const style = ref([] as ViewCss[])
const isSelect = ref(false)
const selectIndex = ref(0)
const size = ref(0)
const tagId = ref('')
const subjectId = ref('')
const errorMsg = ref('')
onLoad((msg) => {
    // console.log(msg);
    subjectId.value = (msg as unknown as Subject)?.id;
})

onShow(() => {
    getQuestionList(subjectId.value).then((res) => {
        question.value = res as Question[];
        size.value = question.value.length;
        isLoading.value = false;
        init();
    })
})

const select = (index : number) => {
    if(isSelect.value) return;
    if(!optionData.value.at(index)?.isCorrect){
        style.value[index].backgroundColor = 'rgba(247, 167, 167, 0.39)'
        style.value[index].color = 'red';
        console.log(question.value[page.value - 1].id, optionData.value[index].id)
        saveQuestionError(question.value[page.value - 1].id, optionData.value[index].id)
            .then((res) => {
                console.log(res)
                errorMsg.value =  res as string;
            })
    }
    optionData.value.forEach((i, index) => {
        if(i.isCorrect){
            style.value[index].backgroundColor = 'rgba(21, 226, 89, 0.096)'
            style.value[index].color = 'green'
        }
    })
    selectIndex.value = index;
    isSelect.value = true;
}

const next = () => {
    if(page.value < size.value){
        page.value++;
        init();
    }else{
        uni.showToast({
            icon: 'none',
            duration: 2000,
            title: '已经是最后一题',
        })
    }
}

const init = () => {
    style.value = [];
    optionData.value = question.value[page.value - 1]?.optionList as Option[];
    optionData.value.forEach(i => {
        style.value.push({backgroundColor: 'rgba(0, 0, 0, 0.020)'} as ViewCss)
    })
    isSelect.value = false;
    selectIndex.value = 0;
    errorMsg.value = '';
}

onLoad((res) => {
    tagId.value = res?.tagId;
})

</script>


<template>
    <view class="body">
        <up-loading-page :loading="isLoading"></up-loading-page>
        <view class="head">
            <view>
                <up-text :text="page + '/' + size "></up-text>
            </view>
            <up-line-progress :percentage="Math.trunc((page) / (size) * 100)"  height="6"></up-line-progress>
        </view>
        <view class="content">
            <view class="title">
                <up-text :text="page+ '. ' + question[page - 1]?.content" size="17"></up-text>
            </view>
            <view @click="select(index)" class="option" :style="style[index]" v-for="(item, index) in question[page - 1]?.optionList" :key="index">
                <view class="left">
                    <up-icon class="choice" v-if="isSelect && item.isCorrect" v-show="item.isCorrect"  size="20" labelPos="right" name="checkmark-circle-fill" :color="style[index]?.color"></up-icon>
                    <up-icon class="choice" v-else-if="isSelect && selectIndex === index" size="20"  labelPos="right" name="close-circle-fill" :color="style[index]?.color"></up-icon>
                    <up-text class="choice" v-else align="center" :text="optionText[index]" :color="style[index]?.color"></up-text>    
                </view>
                <up-text class="choice" type="info" align="center" text="|" :color="style[index]?.color"></up-text>
                <up-text class="text" align="left" :text="item.content" :color="style[index]?.color"></up-text>
            </view>
        </view>
        <view class="alaysis" v-if="errorMsg != ''">
            <up-text text="错误分析：" size="20"></up-text>
            <up-line size=""></up-line>
            <view class="text">
                <up-text :text="errorMsg"></up-text>
            </view>
        </view>
        <view class="footer">
            <view class="row">
                <up-icon class="icon" name="star" label="收藏" labelPos="bottom" size="20"></up-icon>
                <up-icon class="icon" name="file-text" label="错题本" labelPos="bottom" size="20"></up-icon>
                <up-icon class="icon" name="error-circle" label="错误反馈" labelPos="bottom" size="20"></up-icon>
                <up-button class="button" @click="next" type="primary" text="下一题"></up-button>
            </view>
        </view>
    </view>
</template>

<style scoped lang="scss">
page {
    background-color: rgba(169, 219, 219, 0.178);
    height: 100%;
}
.body{
    .head{
        margin-top: 2%;
    }
    .content{
        display: flex;
        flex-direction: column;
        margin: 5%;
        .title{
            padding: 3%;
            margin: 3%;
            padding-bottom: 5%;
            // background-color:
        }
        .option{
            display: flex;
            flex-direction: row;
            height: 10%;
            margin: 3%;
            padding: 3%;
            border-radius: 10px;
            .left{
                width: 10%;
                align-items: center;
                display: flex;
                .choice {
                    // align-items: center;
                    // justify-content: center;
                }
            }
            
            .text{
                flex-grow: 10;
            }
        }
    }
    .alaysis {
        padding: 5%;
        .text {
            padding: 3%;
        }
    }
    .footer{
        position: fixed;
        bottom: 0;
        padding: 5%;
        width: 100%;
        .row{
            display: flex;
            flex-direction: row;
            justify-content: center;
            // align-items: center;
            .icon{
                width: 18%;
            }
            .button{
                width: 30%;
                margin-left: 3%;
                margin-right: 8%;
            }
        }
        
    }
}
</style>