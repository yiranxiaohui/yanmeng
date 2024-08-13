use std::collections::HashSet;
use ndarray::{Array2, s};
use ndarray_linalg::SVD;
use sqlx::FromRow;

use crate::database::mysql;

#[derive(Debug, FromRow)]
pub struct Like {
    liker: i64,
    article_id: i64
}

pub async fn fetch_user_article_likes() -> (Array2<f64>, Vec<i64>, Vec<i64>) {
    let likes = mysql::query_like("SELECT liker, article_id from t_article_like".to_string()).await;
    println!("{:?}", likes);
    let user_ids: Vec<i64> = likes.iter().map(|like| like.liker).collect::<HashSet<_>>().into_iter().collect();
    let article_ids: Vec<i64> = likes.iter().map(|like| like.article_id).collect::<HashSet<_>>().into_iter().collect();
    let num_users = user_ids.len();
    let num_articles = article_ids.len();

    let mut user_item_matrix = Array2::<f64>::zeros((num_users, num_articles));

    for like in likes {
        if let Some(user_index) = user_ids.iter().position(|&id| id == like.liker) {
            if let Some(article_index) = article_ids.iter().position(|&id| id == like.article_id) {
                user_item_matrix[(user_index, article_index)] = 1.0;
            }
        }
    }

    (user_item_matrix, user_ids, article_ids)
}

pub fn matrix_factorization(user_item_matrix: Array2<f64>, num_factors: usize) -> (Array2<f64>, Array2<f64>) {
    let (u, sigma, vt) = user_item_matrix.svd(true, true).unwrap();
    let sigma = Array2::from_diag(&sigma.slice(s![..num_factors]));

    let user_features = u.unwrap().slice(s![.., ..num_factors]).to_owned() * sigma.clone();
    let item_features = vt.unwrap().slice(s![..num_factors, ..]).to_owned();

    (user_features, item_features)
}

// pub fn recommend_items(user_index: usize, user_features: &Array2<f64>, item_features: &Array2<f64>, article_ids: &Vec<i64>) -> Vec<i64> {
//     let predicted_ratings = user_features.row(user_index).dot(&item_features);
//     let mut recommended_items: Vec<(usize, f64)> = predicted_ratings.iter().enumerate().collect();
//
//     recommended_items.sort_by(|a, b| b.1.partial_cmp(a.1).unwrap());
//     recommended_items.iter().map(|&(index, _)| article_ids[index]).collect()
// }