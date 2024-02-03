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

export type ChatData = {
    quiz: string;
    reply: string;
}

export type CommunityData = {
    communityId: number;
    image: string;
    name: string;
}