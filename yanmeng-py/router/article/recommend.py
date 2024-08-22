import pandas as pd
from sklearn.metrics.pairwise import cosine_similarity

from database.mysql.db import get_likes_data_from_database


def get_user_item_matrix(likes_df):
    user_item_matrix = likes_df.pivot(index='liker', columns='article_id', values='article_id')
    user_item_matrix = user_item_matrix.notnull().astype('int')
    return user_item_matrix


def calculate_user_similarity(user_item_matrix):
    user_similarity = cosine_similarity(user_item_matrix)
    user_similarity_df = pd.DataFrame(user_similarity, index=user_item_matrix.index, columns=user_item_matrix.index)
    return user_similarity_df


def get_recommendations(user_id, user_similarity_df, user_item_matrix, top_n=7):
    similar_users = user_similarity_df[user_id].sort_values(ascending=False).index[1:]
    recommended_items = set()

    for similar_user in similar_users:
        liked_items = user_item_matrix.loc[similar_user][user_item_matrix.loc[similar_user] == 1].index.tolist()
        recommended_items.update(liked_items)
        if len(recommended_items) >= top_n:
            break

    return list(recommended_items)[:top_n]


def recommend(user_id: int):
    # 假设已经有数据库连接并提取了数据
    likes_df = get_likes_data_from_database()

    # 数据处理
    user_item_matrix = get_user_item_matrix(likes_df)

    # 计算用户相似度
    user_similarity_df = calculate_user_similarity(user_item_matrix)

    recommendations = get_recommendations(user_id, user_similarity_df, user_item_matrix)
    print(f"Recommended items for user {user_id}: {recommendations}")
    return recommendations
