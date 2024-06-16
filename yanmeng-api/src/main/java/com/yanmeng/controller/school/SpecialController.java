//package com.yanmeng.controller.school;
//
//import com.yanmeng.common.dao.SpecialDao;
//import com.yanmeng.common.domain.node.Special;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/specials")
//@RequiredArgsConstructor
//public class SpecialController {
//
//    private final SpecialDao specialDao;
//
//    // 添加专业到指定学校
//    @PostMapping("/add/{schoolName}")
//    public ResponseEntity<Special> addSpecialToSchool(@PathVariable String schoolName, @RequestBody Special special) {
//        Special addedSpecial = specialDao.addSpecial(schoolName, special);
//        return ResponseEntity.ok(addedSpecial);
//    }
//
//    // 删除指定学校的专业
//    @DeleteMapping("/delete/{schoolName}")
//    public ResponseEntity<Void> deleteSpecialFromSchool(@PathVariable String schoolName, @RequestBody Special special) {
//        specialDao.deleteSpecial(schoolName, special);
//        return ResponseEntity.ok().build();
//    }
//
//    // 更新学校的专业
//    @PutMapping("/update/{schoolName}")
//    public ResponseEntity<Special> updateSpecialInSchool(@PathVariable String schoolName, @RequestBody Special special) {
//        Special updatedSpecial = specialDao.updateSpecial(schoolName, special);
//        return ResponseEntity.ok(updatedSpecial);
//    }
//
//    // 获取学校的所有专业
//    @GetMapping("/get/{schoolName}")
//    public ResponseEntity<List<Special>> getSpecialsBySchoolName(@PathVariable String schoolName) {
//        List<Special> specials = specialDao.getSpecials(schoolName);
//        return ResponseEntity.ok(specials);
//    }
//
//    // 额外功能：搜索具有特定特征的专业
//    @GetMapping("/search")
//    public ResponseEntity<List<Special>> searchSpecials(@RequestParam(required = false) String code, @RequestParam(required = false) Integer year) {
//        List<Special> specials = specialDao.searchSpecials(code, year);
//        return ResponseEntity.ok(specials);
//    }
//}
