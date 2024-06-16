//package com.yanmeng.common.dao;
//
//import com.yanmeng.common.domain.node.Phone;
//import org.springframework.data.neo4j.repository.Neo4jRepository;
//import org.springframework.data.neo4j.repository.query.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//@Repository
//public interface PhoneDao extends Neo4jRepository<Phone,Long> {
//    // 添加电话
//    @Query("MATCH (s:School {name: name}) CREATE (s)-[:HAS_PHONE]->(p:Phone {number: $#{phone.number}}) RETURN p")
//    Phone addPhone(@Param("name") String name, @Param("phone") Phone phone);
//
//    // 删除电话
//    @Query("MATCH (s:School {name: name})-[r:HAS_PHONE]->(p:Phone {number: $#{phone.number}}) DELETE r,p")
//    void deletePhone(@Param("name") String name, @Param("phone") Phone phone);
//
//    // 更新电话
//    @Query("MATCH (s:School {name: name})-[r:HAS_PHONE]->(p:Phone {number: $#{phone.oldNumber}}) SET p.number = $#{phone.newNumber} RETURN p")
//    Phone updatePhone(@Param("name") String name, @Param("phone") Phone phone);
//
//    // 查询电话
//    @Query("MATCH (s:School {name: name})-[:HAS_PHONE]->(p:Phone) RETURN p")
//    List<Phone> getPhones(@Param("name") String name);
//}
