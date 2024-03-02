<script setup lang="ts">
import { onLoad } from '@dcloudio/uni-app';
import type { Community, CommunityArticle, Label } from '@/types/data';
import { ref } from 'vue';
import { getCommunityArticleList, getCommunityLabelList } from '@/api/community/communitty';

const searchValue = ref('');
const labelData = ref([] as Label[]);
const selectLabel = ref(0);
const articleList = ref([] as CommunityArticle[]);
const communityId = ref(0);

onLoad((option) =>{
    let communityData = option as Community;
    communityId.value = communityData.communityId;
    // 获取社区id
    // console.log(communityData.communityId)
    getCommunityLabelList(communityData.communityId)
        .then((res) => {
            // console.log(res);
            labelData.value = res.data;
            if(labelData.value.length > 0){
                getCommunityArticleList(labelData.value[0].labelId)
                    .then((res) => {
                        // console.log(res);
                        articleList.value = res.data;
                    })
            }
        })
})
const back = () => {
    uni.navigateBack();
}
const selectLabelChange = (index: number) => {
    selectLabel.value = index;
    getCommunityArticleList(labelData.value[index].labelId)
        .then((res) => {
            // console.log(res);
            articleList.value = res.data;
        })
}
const editNavTo = () => {
    uni.navigateTo({
        url: '/pages/community/edit?communityId=' + communityId.value + '&articleId=' + -1
    })
}
</script>

<template>
    <view class="body">
        <view class="head">
            <up-row class="u-p-t-20 u-p-b-20">
                <up-col span="1">
                    <u-icon name="arrow-left" size="28" @click="back()"></u-icon>
                </up-col>
                <up-col span="10">
                    <u-search placeholder="请输入你输入的内容" v-model="searchValue" :showAction="false"></u-search>
                </up-col>
                <up-col span="1">
                    <u-icon name="list" size="28"></u-icon>
                </up-col>
            </up-row>
        </view>
        <view>
            <view class="scroll">
                <view v-for="(item, key) in labelData" :key="key" @click="selectLabelChange(key)">
                    <view class="view-text" v-if="key !== selectLabel">
                        <text class="world">{{ item.name }}</text>
                    </view>
                    <view class="view-text-active" v-else>
                        <text class="world-active">{{ item.name }}</text>
                    </view>
                </view>
            </view>
        </view>
        <view class="list-view">
            <view v-for="(item, index) in articleList">
                <view class="article">
                    <view class="u-p-r-5"><up-avatar :src="item.user.avatar"></up-avatar></view>
                    <view class="right">
                        <view class="a-head">
                            <view class="info">
                                <up-text :text="item.user.nickname"></up-text>
                                <up-text :text="item.article.createTime" size="10"></up-text>
                            </view>
                            <u-icon class="icon" name="arrow-down"></u-icon>
                        </view>
                        <view class="content">
                            <up-text :text="item.article.content"></up-text>
                        </view>
                        <view class="buttom">
                            <u-icon name="thumb-up" size="28"></u-icon>
                            <u-icon name="chat" size="28"></u-icon>
                            <u-icon name="share-square" size="28"></u-icon>
                        </view>
                    </view>
                </view>
            </view>
        </view>
        <u-icon class="fixed-button" @click="editNavTo()" name="edit-pen-fill" size="32" color="#ffffff"></u-icon>
    </view>
</template>

<style scoped lang="scss">
page{
    height: 100%;
}
.body{
    display: flex;
    flex-direction: column;
    height: 100%;
    .head{
        margin-top: 9%;
        background-color: #fafafa;
        height: 60px;
    }
    .scroll{
        display: flex;
        overflow-x: auto;
        margin: 5px;

        .view-text{
            padding: 10px;
            border-radius: 10px;
            background-color: #fafafa;
            .world{
                font-size: 15px;
                color: #333333;
                white-space: nowrap;
            }
            
        }
        .view-text-active{
            padding: 10px;
            border-radius: 10px;
            background-color: #333333;
            .world-active{
                font-size: 15px;
                color: #ffffff;
                white-space: nowrap;
            }
        }
    }

    .list-view{
        height: 750px;
        overflow-y: auto; /* 根据需要显示垂直滚动条 */
        // .list{
            .article{
                display: flex;
                flex-direction: row;
                padding: 10px;
                .right{
                    display: flex;
                    flex-direction: column;
                    flex-grow: 9;
                    .a-head{
                        display: flex;
                        flex-direction: row;
                        flex-basis: 100%;
                        .info{
                            display: flex;
                            flex-direction: column;
                            flex-grow:9
                        }
                        .icon{
                            justify-content: center;
                            flex-grow: 1;
                        }
                    }
                    .buttom{
                        padding: 5px;
                        display: flex;
                        flex-direction: row;
                        justify-content: space-between;
                    }
                }
            }
        // }
    }
    .fixed-button {
        position: fixed; /* 固定定位 */
        bottom: 40px; /* 距离底部的距离 */
        right: 20px; /* 距离右侧的距离 */
        width: 70px;
        height: 70px;
        border-radius: 50%;
        justify-content: center;
        align-items: center;
        background-color: #3cb5b5fe;
    }
    
}
</style>