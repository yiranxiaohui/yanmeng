//package com.yanmeng.common.dao;
//
//import com.yanmeng.common.domain.node.School;
//import org.springframework.data.neo4j.repository.Neo4jRepository;
//import org.springframework.data.neo4j.repository.query.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//@Repository
//public interface SchoolDao extends Neo4jRepository<School,Long> {
//    // 根据学校名称查询学校
//    @Query("MATCH (s:School {name: $name}) RETURN s")
//    School findByName(@Param("name") String name);
//
//    // 添加学校
//    @Query("CREATE (s:School {name: $#{school.name}, id: $#{school.id}, province: $#{school.province}, type: $#{school.type}, is_985: $#{school.is985}, is_211: $#{school.is211}, province_area: $#{school.provinceArea}, imageUrl: $#{school.imageUrl}, intro: $#{school.intro}, worldRank: $#{school.worldRank}, comprehensiveRank: $#{school.comprehensiveRank}}) RETURN s")
//    School save(@Param("school") School school);
//
//    // 删除学校
//    @Query("MATCH (s:School {id: $id}) DELETE s")
//    void deleteById(@Param("id") Long id);
//
//    //根据学校名字删除学校
//    @Query("MATCH (s:School {name: $name}) DELETE s")
//    void deleteByName(@Param("name") String name);
//
//    // 更新学校信息
//    @Query("MATCH (s:School {id: $#{school.id}}) SET s = $#{school} RETURN s")
//    School update(@Param("school") School school);
//
//    // 根据学校所在省份和类型推荐相似的学校
//    @Query("MATCH (s:School {province: $province, type: $type}) RETURN s")
//    List<School> recommendByContent(@Param("province") String province, @Param("type") String type);
//
//    // 推荐流行度高的学校
//    @Query("MATCH (s:School) RETURN s ORDER BY s.comprehensiveRank LIMIT 5")
//    List<School> recommendPopularSchools();
//
//    //推荐相似(类型相同,985,211级别相同),按相似度推荐10所学校的学校
//    @Query("MATCH (s1:School {name: $name}) " +
//            "MATCH (s2:School) " +
//            "WHERE s1 <> s2 AND " +
//            "      s1.type = s2.type AND " +
//            "      s1.is_985 = s2.is_985 AND " +
//            "      s1.is_211 = s2.is_211 " +
//            "RETURN s2, " +
//            "       abs(s1.comprehensive_rank - s2.comprehensive_rank) AS rankDifference " +
//            "ORDER BY rankDifference ASC " +
//            "LIMIT 5")
//    List<School> findSimilarSchools(@Param("name") String name);
//
//    //提供相同或相似的专业
//    @Query("MATCH (s:School)-[:OFFERS]->(sp:Special {name: $specialty}) RETURN s")
//    List<School> findSchoolsBySpecialty(@Param("specialty") String specialty);
//
//    //用户的偏好设置（如偏好的学校类型、是否偏好985/211学校等）来个性化推荐学校
//    @Query("MATCH (s:School) WHERE s.type = $type AND s.is_985 = $is985 AND s.is_211 = $is211 RETURN s")
//    List<School> recommendByUserPreferences(@Param("type") String type, @Param("is985") int is985, @Param("is211") int is211);
//}
