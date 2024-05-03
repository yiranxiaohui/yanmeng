import request from "@/utils/request"
import type { Message } from "./types"

export const inquiry = (data : Message) => {
    return request({
        url: '/chat/database',
        data: data,
        method: 'POST'
    })
}