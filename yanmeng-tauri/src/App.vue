<script setup lang="ts">
import { ref } from 'vue';
const active = ref(0)
const tabbars = ref([
    { url: "/", title: "主页", icon: "/tabbar/index" },
    { url: "/teacher", title: "助教", icon: "/tabbar/teacher" },
    { url: "/community", title: "社区", icon: "/tabbar/community" },
    { url: "/message", title: "消息", icon: "/tabbar/message" },
    { url: "/my", title: "我的", icon: "/tabbar/my" }
])

</script>

<template>
    <div class="container">
        <div class="body">
            <RouterView />
        </div>
        <div class="bottom">
            <van-tabbar route v-model="active">
                <van-tabbar-item v-for="(item, index) in tabbars" replace :to="item.url">
                    <span class="title">{{ item.title }}</span>
                    <template #icon="" class="icon">
                        <img :src="active == index ? item.icon+'-active.png' : item.icon+'.png'"/>
                    </template>
                </van-tabbar-item>
            </van-tabbar>
        </div>
    </div>
</template>

<style scoped lang="scss">
.container {
    background-color: whitesmoke;
    width: 100%;
    height: 100%;
    display: flex;
    flex-direction: column;
    .body {
        display: flex;
        width: 100%;
        height: 100%;
    }
    .bottom {
        display: flex;
        flex-basis: 50px;
    }
}
</style>
