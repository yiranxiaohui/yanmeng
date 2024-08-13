use sqlx::{MySql, Pool};
use sqlx::mysql::MySqlPoolOptions;

use crate::config;
use crate::recommend::Like;

pub async fn connect() -> Pool<MySql> {
    let str = config::get_mysql();
    MySqlPoolOptions::new().connect(str.as_str()).await.expect("Mysql连接失败！")
}

pub async fn query_like(sql: String) -> Vec<Like> {
    let pool = connect().await;
    sqlx::query_as::<_, Like>(sql.as_str()).fetch_all(&pool).await.expect("查询出错！")
}