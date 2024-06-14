import { articleLike } from "@/api/community";
import type { Article } from "@/api/community/article/types";

export const like = (article : Article) => {
    article.likeNum += 1;
    articleLike(article.id);
}