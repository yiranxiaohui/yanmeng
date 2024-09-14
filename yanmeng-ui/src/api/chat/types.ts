import type { User } from "../user/types";

export type Chat = {
    quiz: string;
    reply: string;
}

export type Message = {
    sessionId: string,
    content: string,
    sender: User,
    sendTime: string,
}

export type Session = {
    sessionId: string,
    userList: string[]
}

export type SessionList = {
    sessionId: string,
    user: User,
    latestMessage: Message
}

// export type ChatView = {
//     sessionId: string,
    
// }