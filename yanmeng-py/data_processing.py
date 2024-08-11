def get_user_item_matrix(likes_df):
    user_item_matrix = likes_df.pivot(index='liker', columns='article_id', values='article_id')
    user_item_matrix = user_item_matrix.notnull().astype('int')
    return user_item_matrix
