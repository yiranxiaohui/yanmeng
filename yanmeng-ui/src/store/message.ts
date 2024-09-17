import type { Message } from "@/api/chat/types";

export type MessageList = {
    num: number,
    message: Message[]
}

export const addMessage = (message: Message) => {
    let messageList = uni.getStorageSync("chat:message") as MessageList;
    if(Object.keys(messageList).length == 0 || messageList == undefined || messageList == null){
        messageList = {num: 0, message: []} as MessageList
    }
    messageList.message.push(message);
    uni.setStorageSync("chat:message", messageList);
}

export const getMessageList = () => {
    let messageList = uni.getStorageSync("chat:message") as MessageList;
    return messageList;
}