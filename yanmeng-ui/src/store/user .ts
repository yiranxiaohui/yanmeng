import type { AuthInfo } from "@/api/auth/types";

export const checkLoginStatus = () => {
    const authInfo = uni.getStorageSync('authInfo');
    if(Object.keys(authInfo).length == 0){
        // console.log("未登录")
        uni.navigateTo({
            url: '/pages/my/login'
        })
        return false;
    }else {
        // console.log("已登录")
        return true;
    }
}

export const getAuthInfo = () => {
    const authInfo = uni.getStorageSync('authInfo');
    if(Object.keys(authInfo).length != 0){
        return authInfo
    }
}

export const getUserId = () => {
    const authInfo = getAuthInfo() as AuthInfo;
    if(authInfo != null) {
        return authInfo.userId
    }
}