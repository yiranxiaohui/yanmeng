<script setup lang="ts">
import { onLaunch, onShow, onHide } from "@dcloudio/uni-app";
import { checkLoginStatus } from "./store/user ";
import { check_connect } from "@/utils/socket/chatMessage";
import { init } from "@/utils/emqx/init";
onLaunch(() => {
  console.log("App Launch");
});
onShow(() => {
  console.log("App Show");
  const status = checkLoginStatus()
  if(!status) {
    check_connect()
    init();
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
