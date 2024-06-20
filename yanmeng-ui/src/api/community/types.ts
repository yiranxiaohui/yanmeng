import type { User } from "../user/types";

export type Community = {
    id: string;
    image: string;
    name: string;
    author: User;
}

export type Label = {
    id: string;
    name: string;
}

export type Article = {
    id: string;
    author: string;
    content: string;
    createTime: string;
    lastTime: string;
    theme: string;
    likeNum: number;
}

export type CommunityArticle = {
    article: Article;
    user: User;
}