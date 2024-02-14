export type User = {
    userId: string;
    username: string;
    password: string;
    nickname: string;
    sex: string;
    avatar: string;
    phone: string;
    email: string;
};

export type StudyRoom = {
    building: string;
    closeTime: string;
    floor: string;
    openTime: string;
    purpose: string;
    roomNum: string;
    seatTotal: number;
    stId: number;
};

export type Chat = {
    quiz: string;
    reply: string;
}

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