def get_recommendations(user_id, user_similarity_df, user_item_matrix, top_n=7):
    similar_users = user_similarity_df[user_id].sort_values(ascending=False).index[1:]
    recommended_items = set()

    for similar_user in similar_users:
        liked_items = user_item_matrix.loc[similar_user][user_item_matrix.loc[similar_user] == 1].index.tolist()
        recommended_items.update(liked_items)
        if len(recommended_items) >= top_n:
            break

    return list(recommended_items)[:top_n]
