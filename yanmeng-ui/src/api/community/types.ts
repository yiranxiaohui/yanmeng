import type { User } from "../user/types";

export type Community = {
    communityId: number;
    image: string;
    name: string;
}

export type Label = {
    labelId: number;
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