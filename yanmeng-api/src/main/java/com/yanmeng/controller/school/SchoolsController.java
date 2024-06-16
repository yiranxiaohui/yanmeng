//package com.yanmeng.controller.school;
//
//import com.yanmeng.common.dao.SchoolDao;
//import com.yanmeng.common.domain.node.School;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/schools")
//@RequiredArgsConstructor
//public class SchoolsController {
//
//    private final SchoolDao schoolDao;
//
//    // 获取学校通过名字
//    @GetMapping("/search")
//    public ResponseEntity<School> getSchoolByName(@RequestParam String name) {
//        School school = schoolDao.findByName(name);
//        if (school == null) {
//            return ResponseEntity.notFound().build();
//        }
//        return ResponseEntity.ok(school);
//    }
//
//    // 创建学校
//    @PostMapping("/create")
//    public ResponseEntity<School> createSchool(@RequestBody School school) {
//        School savedSchool = schoolDao.save(school);
//        return ResponseEntity.ok(savedSchool);
//    }
//
//    // 更新学校信息
//    @PutMapping("/update")
//    public ResponseEntity<School> updateSchool(@RequestBody School school) {
//        School updatedSchool = schoolDao.update(school);
//        return ResponseEntity.ok(updatedSchool);
//    }
//
//    // 删除学校通过ID
//    @DeleteMapping("/delete/{id}")
//    public ResponseEntity<Void> deleteSchoolById(@PathVariable Long id) {
//        schoolDao.deleteById(id);
//        return ResponseEntity.ok().build();
//    }
//
//    // 删除学校通过名字
//    @DeleteMapping("/deleteByName")
//    public ResponseEntity<Void> deleteSchoolByName(@RequestParam String name) {
//        schoolDao.deleteByName(name);
//        return ResponseEntity.ok().build();
//    }
//
//    // 推荐学校基于省份和类型
//    @GetMapping("/recommend")
//    public ResponseEntity<List<School>> recommendSchools(@RequestParam String province, @RequestParam String type) {
//        List<School> schools = schoolDao.recommendByContent(province, type);
//        return ResponseEntity.ok(schools);
//    }
//
//    // 获取排名前五的流行学校
//    @GetMapping("/popular")
//    public ResponseEntity<List<School>> getPopularSchools() {
//        List<School> schools = schoolDao.recommendPopularSchools();
//        return ResponseEntity.ok(schools);
//    }
//
//    // 获取与特定学校相似的学校
//    @GetMapping("/similar/{name}")
//    public ResponseEntity<List<School>> getSimilarSchools(@PathVariable String name) {
//        List<School> schools = schoolDao.findSimilarSchools(name);
//        return ResponseEntity.ok(schools);
//    }
//
//    // 根据特殊专业推荐学校
//    @GetMapping("/bySpecialty")
//    public ResponseEntity<List<School>> getSchoolsBySpecialty(@RequestParam String specialty) {
//        List<School> schools = schoolDao.findSchoolsBySpecialty(specialty);
//        return ResponseEntity.ok(schools);
//    }
//
//    // 根据用户偏好推荐学校
//    @GetMapping("/byPreferences")
//    public ResponseEntity<List<School>> recommendByPreferences(@RequestParam String type, @RequestParam int is985, @RequestParam int is211) {
//        List<School> schools = schoolDao.recommendByUserPreferences(type, is985, is211);
//        return ResponseEntity.ok(schools);
//    }
//
//}
