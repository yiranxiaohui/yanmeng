from fastapi import APIRouter

from router.article.recommend import recommend

app = APIRouter()


@app.get("/recommend")
def get_article_list(user_id: int):
    return {
        "code": 200,
        "msg": "获取成功！",
        "data": recommend(user_id)
    }
