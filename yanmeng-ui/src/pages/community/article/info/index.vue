<script setup lang="ts">
import {getArticleInfo, getArticleReview, postArticleReview} from '@/api/community/article';
import type {UserArticle} from '@/api/community/article/types';
import {onLoad, onShow} from '@dcloudio/uni-app';
import {ref} from 'vue';
import yLike from '@/pages/community/components/y-like.vue'
import yFollow from '@/pages/community/components/y-follow.vue'

const articleId = ref('')
const userArticle = ref({
  user: {
    nickname: ''
  },
  article: {
    likeNum: 0
  }
} as UserArticle)
const common = ref('')

onLoad((options) => {
  const data = options as { articleId: string };
  articleId.value = data.articleId;
})
onShow(() => {
  init()
})
const init = () => {
  getArticleInfo(articleId.value)
      .then((res) => {
        userArticle.value = res as UserArticle;
        getArticleReview(articleId.value)
            .then((res) => {
              userArticle.value.reviewList = res as UserArticle['reviewList'];
            })
      })
}
function sendReview() {
  postArticleReview(articleId.value, common.value)
      .catch((err) => {
        init();
        common.value = '';
      })
}

</script>

<template>
  <view class="content">
    <view class="article">
      <view class="head">
        <view class="u-p-r-5">
          <up-avatar :src="userArticle.user.avatar"></up-avatar>
        </view>
        <view class="right">
          <view>
            <view class="a-head">
              <view class="info">
                <up-text :text="userArticle.user.nickname"></up-text>
                <uni-dateformat :date="userArticle.article.createTime" style="font-size: 10px;"></uni-dateformat>
              </view>
              <y-follow style="width: 20%;"></y-follow>
            </view>
            <view>
              <up-text :text="userArticle.article.content"></up-text>
            </view>
          </view>
          <view class="buttom">
            <y-like v-model="userArticle.article"></y-like>
            <u-icon name="chat" size="28"></u-icon>
            <u-icon name="share-square" size="28"></u-icon>
          </view>
        </view>
      </view>
      <view class="common">
        <view>
          <view style="display: flex; align-items: center; margin-bottom: 10px;">
            <up-text text="评论"></up-text>
            <up-text v-if="userArticle.reviewList" :text="'共有' + userArticle.reviewList.length + '条评论'" align="right" color="#999"></up-text>
          </view>
          <view class="reviewList" v-for="(item, index) in userArticle.reviewList" :key="index">
            <view class="u-p-r-5"><up-avatar :src="item.user.avatar"></up-avatar></view>
            <view class="right">
              <view>
                <view class="a-head"  >
                  <view class="info">
                    <up-text :text="item.user.nickname"></up-text>
                    <uni-dateformat :date="item.review.time" style="font-size: 10px;"></uni-dateformat>
                  </view>
                </view>
                <view>
                  <up-text :text="item.review.content"></up-text>
                </view>
              </view>
            </view>
          </view>
          <view class="reviewList" v-if="userArticle.reviewList" style="margin: 5%"></view>
          <view class="reviewList" v-else>
            <up-text text="暂无评论" lineHeight="30" align="center" color="#999"></up-text>
          </view>
        </view>
      </view>
    </view>

    <view class="footer">
      <up-input class="input" v-model="common" confirmType="send" placeholder="请输入内容" @confirm="sendReview"></up-input>
      <up-icon class="icon" name="mic" size="28"></up-icon>
      <up-icon class="icon" name="photo" size="28"></up-icon>
      <up-icon class="icon" name="star" size="28"></up-icon>
      <up-icon class="icon" name="share" size="28"></up-icon>
    </view>
  </view>
</template>

<style scoped lang="scss">
page {
  height: 100%;
  width: 100%;
}

.content {
  height: 100%;
  width: 100%;
  display: flex;
  flex-direction: column;
  background-color: whitesmoke;

  .article {
    flex: 1;

    .head, .reviewList {
      display: flex;
      flex-direction: row;
      padding: 10px;
      background-color: white;

      .right {
        display: flex;
        flex-direction: column;
        flex-grow: 9;

        .a-head {
          display: flex;
          flex-direction: row;
          flex-basis: 100%;

          .info {
            display: flex;
            flex-direction: column;
            flex-grow: 9
          }

          .icon {
            justify-content: center;
            flex-grow: 1;
          }
        }

        .buttom {
          padding: 5px;
          display: flex;
          justify-content: space-between;
        }
      }
    }

    .reviewList {
      border-top: 1px solid #e3e3e3;
      background-color: white;
    }

    .common {
      margin-top: 5%;
      background-color: white;
      padding: 5% 5% 0;
    }
  }

  .footer {
    position: fixed;
    bottom: 0;
    background-color: white;
    display: flex;
    width: 100%;
    flex-direction: row;
    padding: 3% 1%;
    .input {
      border-radius: 20px;
      background-color: whitesmoke;
    }

    .icon {
      padding-left: 2%;
      padding-right: 2%;
    }
  }
}
</style>