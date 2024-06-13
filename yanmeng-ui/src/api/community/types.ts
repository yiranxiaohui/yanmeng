import type { User } from "../user/types";

export type Community = {
    id: string;
    image: string;
    name: string;
}

export type Label = {
    id: string;
    name: string;
}

export type Article = {
    articleId: string;
    author: string;
    content: string;
    createTime: string;
    lastTime: string;
    theme: string;
}

export type CommunityArticle = {
    article: Article;
    user: User;
}