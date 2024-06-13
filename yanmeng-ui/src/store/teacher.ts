import type { LoginResult } from "@/api/auth/types";
import { getReply, sendMessage } from "@/api/chat/chat";
import type { Ref } from "vue";

export const send = (message: string, reply: String) => {
    return new Promise((resolve, reject) => {
        const url = 'http://127.0.0.1:16888/chat'
        const token : LoginResult = uni.getStorageSync('token');
        const payload = {
            userInput: message
        }
        uni.request({
            url: url,
            method: 'POST',
            responseType: 'arraybuffer',
            header: {
                "Content-Type": "application/json",
                "Authorization": token.tokenType + " " + token.accessToken
            },
            data: payload,
            success: (res) => {
              // 通过 TextDecoder 将二进制数据转换为字符串
              const decoder = new TextDecoder('utf-8');
              const stream = res.data;
              if(stream instanceof ArrayBuffer) processStream(stream, reply);
              console.log("-->")
            }
          });
    })
}

const processStream = (stream: ArrayBuffer, reply: String) => {
    const decoder = new TextDecoder('utf-8');
    let offset = 0;
    const chunkSize = 1024; // 定义每块的大小
    
    while (offset < stream.byteLength) {
        const end = Math.min(offset + chunkSize, stream.byteLength);
        const chunk = readChunk(stream, offset, end);
        const text = decoder.decode(chunk, { stream: true });
        console.log(text); // 处理数据块
        reply.concat(text);
        offset = end;
    }
};

const readChunk = (stream: ArrayBuffer, start: number, end: number): ArrayBuffer => {
    if (start < 0 || end > stream.byteLength || start >= end) {
        throw new Error("无效的开始或结束位置");
    }
    return stream.slice(start, end);
};
