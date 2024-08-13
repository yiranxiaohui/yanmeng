use std::fs;
use serde::Deserialize;

#[derive(Deserialize, Debug)]
pub struct Config {
    pub mysql: Mysql
}

#[derive(Debug, Deserialize)]
pub struct Mysql {
    pub username: String,
    pub password: String,
    pub url: String,
    pub port: String,
    pub database: String
}

pub fn init() -> Config {
    let content = fs::read_to_string("config.toml").expect("读取配置文件失败，请检查配置文件是否存在！");
    let config: Config = toml::from_str(content.as_str()).expect("读取配置文件失败，请检查配置文件格式是否符合要求！");
    return config;
}

pub fn get_mysql() -> String {
    let config = init();
    let mysql = config.mysql;
    format!("mysql://{}:{}@{}:{}/{}", mysql.username, mysql.password, mysql.url, mysql.port, mysql.database)
}