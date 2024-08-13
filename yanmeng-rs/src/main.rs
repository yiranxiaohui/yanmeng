use crate::recommend::{matrix_factorization};

mod config;
mod database;
mod recommend;

#[tokio::main]
async fn main() {
    let (user_item_matrix, user_ids, article_ids) = recommend::fetch_user_article_likes().await;
    let (user_features, item_features) = matrix_factorization(user_item_matrix, 2);

    let user_index = user_ids.iter().position(|&id| id == 53429635672838144).unwrap();

    println!("{:?}", user_features);
    println!("{:?}", item_features);
    // let recommendations = recommend_items(user_index, &user_features, &item_features, &article_ids);

    // println!("推荐的文章: {:?}", recommendations);
}
