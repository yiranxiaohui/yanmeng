import type { User } from "@/api/user/types";

export type UserArticle = {
    user: User;
    article: Article;
    reviewList: ReviewList[];
}

export type Article = {
    id: string;
    author: string;
    content: string;
    createTime: string;
    lastTime: string;
    theme: string;
    isLike: boolean;
    likeNum: number;
}

export type ReviewList = {
    review: Review;
    user: User;
}

export type Review = {
    id: string;
    content: string;
    time: string;
}