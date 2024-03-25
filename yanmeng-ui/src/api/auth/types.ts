export type Login = {
    username: string,
    password: string, // 密码
    rememberMe: boolean, // 记住我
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