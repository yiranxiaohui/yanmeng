<script setup lang="ts">
import { onLaunch, onShow, onHide } from "@dcloudio/uni-app";
import { checkLoginStatus } from "./store/user ";
import { check_connect } from "@/utils/socket/chatMessage";
onLaunch(() => {
  console.log("App Launch");
});
onShow(() => {
  console.log("App Show");
  checkLoginStatus()
  check_connect()
});
onHide(() => {
  console.log("App Hide");
});
</script>
<style lang="scss">
@import "~@/static/iconfont.css";
@import "uview-plus/index.scss";
</style>
