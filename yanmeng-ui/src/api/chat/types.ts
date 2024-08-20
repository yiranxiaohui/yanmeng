import type { User } from "../user/types";

export type Chat = {
    quiz: string;
    reply: string;
}

export type Message = {
    sessionId: string,
    content: string,
    sender: string,
    sendTime: String,
}

export type Session = {
    sessionId: string,
    opposite: User
    latestMessage: Message
}