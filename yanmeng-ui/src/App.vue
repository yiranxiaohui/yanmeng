<script setup lang="ts">
import { onLaunch, onShow, onHide } from "@dcloudio/uni-app";
import { checkLoginStatus } from "./store/user ";
import { init } from "@/utils/emqx/init";
onLaunch(() => {
  console.log("App Launch");
});
onShow(() => {
  console.log("App Show");
  const status = checkLoginStatus()
  if(status) {
    // #ifdef H5
    // init();
    // #endif
  }
});
onHide(() => {
  console.log("App Hide");
});
</script>
<style lang="scss">
@import "~@/static/iconfont.css";
@import "uview-plus/index.scss";
</style>
