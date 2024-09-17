export type Login = {
    username: string,
    password: string, // 密码
    rememberMe: boolean, // 记住我
    captcha: Captcha, // 验证码
}

export type LoginResult = {
    accessToken: string,
    refreshToken: string,
    expires: number,
    tokenType: string,
}

export type AuthInfo = {
    userId: string,
    nickname: string,
    avatar: string,
    roles: string[],
    permissions: string[],
}

export type Captcha = {
    captchaBase64: string,
    captchaKey: string,
    captchaCode: string,
}

export type RegisterInfo = {
    nickname: string,
    // avatar: string,
    username: string,
    password: string,
    sex: string,
    phone: string,
    captcha: Captcha
}