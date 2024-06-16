//package com.yanmeng.common.dao;
//
//import com.yanmeng.common.domain.node.Site;
//import org.springframework.data.neo4j.repository.Neo4jRepository;
//import org.springframework.data.neo4j.repository.query.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//@Repository
//public interface SiteDao extends Neo4jRepository<Site,Long> {
//    // 添加网站
//    @Query("MATCH (s:School {name: name}) CREATE (s)-[:HAS_SITE]->(si:Site {url: $#{site.url}}) RETURN si")
//    Site addSite(@Param("name") String name, @Param("site") Site site);
//
//    // 删除网站
//    @Query("MATCH (s:School {name: name})-[r:HAS_SITE]->(si:Site {url: $#{site.url}}) DELETE r,si")
//    void deleteSite(@Param("name") String name, @Param("site") Site site);
//
//    // 更新网站
//    @Query("MATCH (s:School {name: name})-[r:HAS_SITE]->(si:Site {url: $#{site.oldUrl}}) SET si.url = $#{site.newUrl} RETURN si")
//    Site updateSite(@Param("name") String name, @Param("site") Site site);
//
//    // 查询网站
//    @Query("MATCH (s:School {name: name})-[:HAS_SITE]->(si:Site) RETURN si")
//    List<Site> getSites(@Param("name") String name);
//}
