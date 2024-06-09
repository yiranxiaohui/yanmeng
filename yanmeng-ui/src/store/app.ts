import { check } from "@/api/version";
import type { Version } from "@/api/version/type";

export const updateVersion = (version : string) => {
    // #ifdef APP-PLUS
    const task = uni.downloadFile({
        url: 'http://yanmeng.huinao.top:19000/yanmeng/version/'+version+'.apk',
        success: (res) => {
            if(res.statusCode == 200){
                plus.runtime.install(
                    res.tempFilePath, {
                        force: true
                    },
                    () => {
                        uni.hideLoading();
                        uni.showToast({title: '更新成功，重启中', duration: 2000});
                        plus.runtime.restart();
                    },
                    () => {
                        uni.hideLoading();
                        uni.showToast({title: '更新失败', duration: 2000});
                    }
                )
            }
        },
        complete: () => {},
        fail: (res) => {
            uni.showToast({title: '您已是最新版', duration: 2000});
        }
    })
    // #endif
    // #ifdef H5
    uni.showToast({
        icon: 'none',
        duration: 2000,
        title: '不支持版本更新',
    })
    // #endif
    return task;
}

export const checkVersion = async () => {
    const systemInfo = uni.getSystemInfoSync()
    const version = systemInfo.appVersion
    const res = await check(version) as Version;
    console.log(res.isLatest);
    if(res.isLatest){
        uni.showToast({title: '您已经是最新版', duration: 2000});
    }
    return res;
}