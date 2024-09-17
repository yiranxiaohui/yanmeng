import { doLogin } from "@/api/auth";
import { LoginResult } from "@/api/auth/type";
import { defineStore } from "pinia";
import { computed, ref } from "vue";

export const useAuthStore = defineStore('auth', () => {
    const tokenType = ref('');
    const accessToken = ref('');
    const refreshToken = ref('');
    const expires = ref('');
    const getToken = computed(() => tokenType.value + accessToken.value)
    function login(username : string, password : string) {
        doLogin({
            username, password,
            rememberMe: false,
            captcha: {
                captchaBase64: '',
                captchaKey: '',
                captchaCode: ''
            }
        }).then((res) => {
            const result = res.data as LoginResult;
            accessToken.value = result.accessToken;
            expires.value = result.expires;
            refreshToken.value = result.refreshToken;
            tokenType.value = result.tokenType;
        })
    }
    return {
        tokenType, accessToken, refreshToken, expires,
        getToken,
        login
    }
})