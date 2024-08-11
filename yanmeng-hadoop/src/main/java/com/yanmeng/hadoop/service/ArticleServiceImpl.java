package com.yanmeng.hadoop.service;

import com.yanmeng.common.base.service.ArticleLikeBaseService;
import lombok.RequiredArgsConstructor;
import org.apache.mahout.cf.taste.impl.model.MySQLJDBCIDMigrator;
import org.apache.mahout.cf.taste.impl.model.file.FileDataModel;
import org.apache.mahout.cf.taste.model.DataModel;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;

@Service
@RequiredArgsConstructor
public class ArticleServiceImpl implements ArticleService {
    private final ArticleLikeBaseService articleLikeBaseService;
    private final DataSource dataSource;

    @Override
    public void getArticleList() {
//        DataModel dataModel = new MySQLJDBCIDMigrator(dataSource, "t_article_like", "liker", "article_id", 1, null);
    }
}
