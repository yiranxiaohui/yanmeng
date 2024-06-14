import type { User } from "@/api/user/types";

export type UserArticle = {
    user: User;
    article: Article;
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