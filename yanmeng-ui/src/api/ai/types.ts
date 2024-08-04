export type SearchImage = {
    questionUrl: string;
    prompt: string;
}

export type SearchHistory = {
    id: number;
    questionUrl?: string;
    answer: string;
    question: string;
    createTime: string;
}