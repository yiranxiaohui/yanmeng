//package com.yanmeng.common.dao;
//
//import com.yanmeng.common.domain.node.Email;
//import org.springframework.data.neo4j.repository.Neo4jRepository;
//import org.springframework.data.neo4j.repository.query.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//
//@Repository
//public interface EmailDao extends Neo4jRepository<Email,Long> {
//    // 添加邮箱
//    @Query("MATCH (s:School {name: name}) CREATE (s)-[:HAS_EMAIL]->(e:Email {address: $#{email.address}}) RETURN e")
//    Email addEmail(@Param("name") String name, @Param("email") Email email);
//
//    // 删除邮箱
//    @Query("MATCH (s:School {name: name})-[r:HAS_EMAIL]->(e:Email {address: $#{email.address}}) DELETE r,e")
//    void deleteEmail(@Param("name") String name, @Param("email") Email email);
//
//    // 更新邮箱
//    @Query("MATCH (s:School {name: name})-[r:HAS_EMAIL]->(e:Email {address: $#{email.oldAddress}}) SET e.address = $#{email.newAddress} RETURN e")
//    Email updateEmail(@Param("name") String name, @Param("email") Email email);
//
//    // 查询邮箱
//    @Query("MATCH (s:School {name: name})-[:HAS_EMAIL]->(e:Email) RETURN e")
//    List<Email> getEmails(@Param("name") String name);
//}
