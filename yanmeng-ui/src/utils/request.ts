import type { LoginResult } from "@/api/auth/types";
import { Server } from "@/config/server";

function service(options : UniNamespace.RequestOptions) {
    console.log('request')
    options.url = Server + options.url;
    const token : LoginResult = uni.getStorageSync('token');

    options.header = {
        "Content-Type": "application/json",
    };
    if(token.tokenType !== undefined && token.accessToken !== undefined){
        options.header["Authorization"] = token.tokenType + " " + token.accessToken;
    }

    return new Promise((resolve, reject) => {
        options.success = (res: any) => {
            const result = res.data as MyResult;
            if(result.code === 200)
                resolve(result.data);
            else{
                uni.showToast({
                    icon: 'none',
                    duration: 2000,
                    title: result.msg,
                })
                reject(result.msg);
            }
        };
        options.fail = (err: any) => {
            uni.showToast({
                icon: 'none',
                duration: 2000,
                title: '网络异常',
            })
            reject(err);
        }
        uni.request(options);
    })
}

export type MyResult = {
    code: number;
    msg: string;
    data: any;
};

export default service