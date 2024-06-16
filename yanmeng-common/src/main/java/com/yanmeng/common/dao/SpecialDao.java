//package com.yanmeng.common.dao;
//
//import com.yanmeng.common.domain.node.Special;
//import org.springframework.data.neo4j.repository.Neo4jRepository;
//import org.springframework.data.neo4j.repository.query.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//@Repository
//public interface SpecialDao extends Neo4jRepository<Special,Long> {
//
//    // 根据学校名添加专业
//    @Query("MATCH (s:School {name: $name}) CREATE (s)-[:OFFERS]->(sp:Special {year: $#{special.year}, degreeType: $#{special.degreeType}, code: $#{special.code}, name: $#{special.name}, total: $#{special.total}, politics: $#{special.politics}, english: $#{special.english}, specialOne: $#{special.specialOne}, specialTwo: $#{special.specialTwo}}) RETURN sp")
//    Special addSpecial(@Param("name") String name, @Param("special") Special special);
//
//    // 删除专业
//    @Query("MATCH (s:School {name: $name})-[r:OFFERS]->(sp:Special {code: $#{special.code}}) DELETE r,sp")
//    void deleteSpecial(@Param("name") String name, @Param("special") Special special);
//
//    // 更新专业
//    @Query("MATCH (s:School {name: $name})-[r:OFFERS]->(sp:Special {code: $#{special.oldCode}}) SET sp.year = $#{special.year}, sp.degreeType = $#{special.degreeType}, sp.code = $#{special.newCode}, sp.name = $#{special.name}, sp.total = $#{special.total}, sp.politics = $#{special.politics}, sp.english = $#{special.english}, sp.specialOne = $#{special.specialOne}, sp.specialTwo = $#{special.specialTwo} RETURN sp")
//    Special updateSpecial(@Param("name") String name, @Param("special") Special special);
//
//    // 查询专业
//    @Query("MATCH (s:School {name: name})-[:OFFERS]->(sp:Special) RETURN sp")
//    List<Special> getSpecials(@Param("name") String name);
//
//    @Query("MATCH (s:School)-[:OFFERS]->(sp:Special) WHERE ($code IS NULL OR sp.code = $code) AND ($year IS NULL OR sp.year = $year) RETURN sp")
//    List<Special> searchSpecials(@Param("code") String code, @Param("year") Integer year);
//}
