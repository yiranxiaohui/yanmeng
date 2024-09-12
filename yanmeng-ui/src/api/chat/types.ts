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