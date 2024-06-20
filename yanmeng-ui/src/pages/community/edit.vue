<script setup lang="ts">
import { getArticleInfo, getCommunityInfo, publishArticle, getCommunityLabelList } from '@/api/community';
import type { Article, Community, Label } from '@/api/community/types';
import type { Css } from '@/types';
import { onLoad } from '@dcloudio/uni-app';
import { ref } from 'vue';

const article = ref({} as Article);
const community = ref({
    name: ''
} as Community);
const labelList = ref([] as Label[])
const labelColor = ref([] as Css[])
const labelIndex = ref(0)

onLoad((option) => {
    let Data = option as { 'articleId': string, 'communityId': string};
    community.value.id = Data.communityId;
    getCommunityInfo(Data.communityId)
        .then((data) => {
            community.value = data as Community;
        })
    getCommunityLabelList(Data.communityId)
        .then((res) => {
            labelList.value =  res as Label[];
            // labelColor.value = new Array<Css>({backgroundColor: ''});
            labelColor.value = Array.from<Css, Css>({ length: labelList.value.length }, () => ({backgroundColor: '' }));
        })
    if(Data.articleId != undefined){
        // 获取文章详情
        getArticleInfo(Data.articleId)
            .then((res) => {
                // console.log(res);
            })
    }
})

const publish = () => {
    // 发布文章
    article.value.content = inputValue.value;
    publishArticle(community.value.id, labelList.value[labelIndex.value].id, article.value)
        .then((res) => {
            back()
        })
}

const inputValue = ref('');

const back = () => {
    // console.log(article.value);
    uni.navigateBack();
}
const changeLabel = (index : number) => {
    // console.log(labelColor.value)
    labelColor.value[labelIndex.value] = {backgroundColor: ''}
    labelColor.value[index] = {backgroundColor: 'rgba(84, 206, 236, 0.342)'}
    labelIndex.value = index;
}
</script>

<template>
    <view class="body">
        <view class="head">
            <up-text class="cancal" align="center" text="取消" @click="back();"></up-text>
            <up-text class="name" align="center" :text="community.name"></up-text>
            <up-text class="release" @click="publish()" align="center" text="发布"></up-text>
        </view>
        <up-line></up-line>
        <view class="select">
            <up-text class="text" text="选择版区"></up-text>
            <scroll-view scroll-x="true" class="scroll">
                <view class="tabs">
                    <view class="row" :style="{backgroundColor: labelColor[index].backgroundColor}" v-for="(item, index) in labelList" @click="changeLabel(index)">
                        {{ item.name }}
                    </view>
                </view>
            </scroll-view>
        </view>
        <view class="input">
            <up-textarea
                class="input"
                v-model="inputValue"
                placeholder="请输入内容"
                border="none"
                height="600"
                maxlength="1000"
				:adjustPosition="false"
                count >
            </up-textarea>
        </view>
    </view>
</template>

<style lang="scss" scoped>
#page {
    height: 100%;
    width: 100%;
}
.body{
    width: 100%;
    display: flex;
    flex-direction: column;
    height: 100%;
    .head{
        display: flex;
        flex-direction: row;
        margin-top: var(--status-bar-height);
        height: 60px;
        margin-left: 5%;
        margin-right: 5%;
        .cancal{
            flex-grow: 1;
        }
        .name{
            flex-grow: 8;
        }
        .release{
            flex-grow: 1;
        }
    }
    .select {
        width: 100%;
        padding:4%;
        display: flex;
        flex-direction: row;
        .text {
            width: 30%;
        }
        .scroll {
            width: 75%;
            padding-right: 5%;
            .tabs {
                display: flex;
                flex-direction: row;
                width: 100%;
                .row {
                    border: 1px solid rgba(112, 110, 110, 0.685);
                    border-radius: 15px;
                    margin-left: 1%;
                    margin-right: 1%;
                    white-space: nowrap;
                    display: flex;
                    justify-content: center;
                    padding-left: 2%;
                    padding-right: 2%;
                    padding-top: 1%;
                    padding-bottom: 1%;
                    color: rgba(50, 52, 54, 0.61);
                }
            }
        }
    }
    .input{
        height:80%;
    }
}
</style>