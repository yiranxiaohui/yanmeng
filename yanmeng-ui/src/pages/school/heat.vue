<template>
  <view class="container">
    <web-view class="webview" :src="webUrl" @message="onWebViewMessage"></web-view>
  </view>
</template>

<script>
export default {
  data() {
    return {
      webUrl: 'http://114.132.83.76/index.html' // 替换为你想嵌入的外部静态网页URL
    };
  },
  onLoad() {
    this.setScreenOrientation();
  },
  methods: {
    setScreenOrientation() {
      // 检测当前环境
      uni.getSystemInfo({
        success: (res) => {
          if (res.platform === 'android' || res.platform === 'ios') {
            // 仅在 App 环境下使用 uni.setScreenOrientation
            if (uni.canIUse('setScreenOrientation')) {
              uni.setScreenOrientation({
                orientation: 'landscape' // 或者 'landscape-reverse'
              });
            } else {
              console.warn('当前环境不支持设置屏幕方向');
            }
          } else {
            // 对于其他平台（如H5、小程序），可以使用CSS或其他提示
            console.warn('设置横屏功能仅在App端可用，请手动横屏观看');
          }
        },
        fail: (err) => {
          console.error('获取系统信息失败', err);
        }
      });
    },
    onWebViewMessage(event) {
      // 处理来自web-view的消息
      console.log('Message from web-view:', event.detail.data);
    }
  }
};
</script>

<style>
.container {
  width: 100vw; /* 使用视口宽度 */
  height: 100vh; /* 使用视口高度 */
  display: flex;
  justify-content: center;
  align-items: center;
  overflow: hidden; /* 确保不会有滚动条 */
}

.webview {
  width: 100%;
  height: 100%;
}
</style>
