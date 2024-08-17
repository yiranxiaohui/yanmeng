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

export const getSessionMessageList = (sessionId: string) => {
    return request({
        url: '/chat/message/list',
        method: 'GET',
        data: {
            sessionId: sessionId
        }
    })
}

export const sendChatMessage = (content: string, sessionId: string, oppositeId: string) => {
    return request({
        url: '/chat/message/send',
        method: 'POST',
        data: {
            content: content,
            sessionId: sessionId,
            oppositeId: oppositeId
        }
    })
}

export const createSession = (userId: string, oppositeId: string) => {
    return request({
        url: '/chat/session/create',
        method: 'POST',
        data: {
            userId: userId,
            oppositeId: oppositeId,
        }
    })
}