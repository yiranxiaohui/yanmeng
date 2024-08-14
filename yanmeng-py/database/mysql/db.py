import mysql.connector
import pandas as pd


def get_likes_data_from_database():
    conn = mysql.connector.connect(
        host="120.25.125.227",
        port="16306",
        user="yanmeng",
        password="yanmeng",
        database="yanmeng"
    )
    query = "SELECT liker, article_id from t_article_like"
    likes_df = pd.read_sql(query, conn)
    conn.close()
    return likes_df
