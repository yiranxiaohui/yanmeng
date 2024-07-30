import request from "@/utils/request"
import type { Message } from "./types"


export const inquiry = (message : Message) => {
    return request({
        url: '/chat/database',
        method: 'POST',
        data: {
            sessionId: message.sessionId,
            content: message.content
        }
    })
}

export const getSessionList = () => {
    return request({
        url: '/chat/session/list',
        method: 'GET',
    })
}