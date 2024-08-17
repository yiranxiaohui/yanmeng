import json
import string

import fastapi
import uvicorn

from data_processing import get_user_item_matrix
from database.mysql.db import get_likes_data_from_database
from recommend import get_recommendations
from school_predict import school_predict
from similarity import calculate_user_similarity

app = fastapi.FastAPI()


def get(user_id):
    # 假设已经有数据库连接并提取了数据
    likes_df = get_likes_data_from_database()

    # 数据处理
    user_item_matrix = get_user_item_matrix(likes_df)

    # 计算用户相似度
    user_similarity_df = calculate_user_similarity(user_item_matrix)

    # 获取推荐
    # user_id = 72466355294703616  # 示例用户ID
    recommendations = get_recommendations(user_id, user_similarity_df, user_item_matrix)
    print(f"Recommended items for user {user_id}: {recommendations}")
    return recommendations


@app.get("/article/recommend")
def get_article_list(user_id: int):
    return {
        "code": 200,
        "msg": "获取成功！",
        "data": get(user_id)
    }


@app.get("/school/predict")
def get_school_predict(school_name: str, special_name: str):
    res = school_predict(school_name, special_name)
    # return json.load(res)
    return res


if __name__ == '__main__':
    uvicorn.run(app=app, host="0.0.0.0", port=16800)
