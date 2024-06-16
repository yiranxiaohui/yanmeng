//package com.yanmeng.controller.school;
//
//import com.yanmeng.common.dao.EmailDao;
//import com.yanmeng.common.dao.PhoneDao;
//import com.yanmeng.common.dao.SiteDao;
//import com.yanmeng.common.domain.node.Email;
//import com.yanmeng.common.domain.node.Phone;
//import com.yanmeng.common.domain.node.Site;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/contacts")
//public class ContactController {
//
//    @Autowired
//    private EmailDao emailDao;
//    @Autowired
//    private SiteDao siteDao;
//    @Autowired
//    private PhoneDao phoneDao;
//
//    // 添加电话
//    @PostMapping("/phone/add/{schoolName}")
//    public ResponseEntity<Phone> addPhone(@PathVariable String schoolName, @RequestBody Phone phone) {
//        Phone addedPhone = phoneDao.addPhone(schoolName, phone);
//        return ResponseEntity.ok(addedPhone);
//    }
//
//    // 删除电话
//    @DeleteMapping("/phone/delete/{schoolName}")
//    public ResponseEntity<Void> deletePhone(@PathVariable String schoolName, @RequestBody Phone phone) {
//        phoneDao.deletePhone(schoolName, phone);
//        return ResponseEntity.ok().build();
//    }
//
//    // 更新电话
//    @PutMapping("/phone/update/{schoolName}")
//    public ResponseEntity<Phone> updatePhone(@PathVariable String schoolName, @RequestBody Phone phone) {
//        Phone updatedPhone = phoneDao.updatePhone(schoolName, phone);
//        return ResponseEntity.ok(updatedPhone);
//    }
//
//    // 查询电话
//    @GetMapping("/phone/get/{schoolName}")
//    public ResponseEntity<List<Phone>> getPhones(@PathVariable String schoolName) {
//        List<Phone> phones = phoneDao.getPhones(schoolName);
//        return ResponseEntity.ok(phones);
//    }
//
//    // 添加邮箱
//    @PostMapping("/email/add/{schoolName}")
//    public ResponseEntity<Email> addEmail(@PathVariable String schoolName, @RequestBody Email email) {
//        Email addedEmail = emailDao.addEmail(schoolName, email);
//        return ResponseEntity.ok(addedEmail);
//    }
//
//    // 删除邮箱
//    @DeleteMapping("/email/delete/{schoolName}")
//    public ResponseEntity<Void> deleteEmail(@PathVariable String schoolName, @RequestBody Email email) {
//        emailDao.deleteEmail(schoolName, email);
//        return ResponseEntity.ok().build();
//    }
//
//    // 更新邮箱
//    @PutMapping("/email/update/{schoolName}")
//    public ResponseEntity<Email> updateEmail(@PathVariable String schoolName, @RequestBody Email email) {
//        Email updatedEmail = emailDao.updateEmail(schoolName, email);
//        return ResponseEntity.ok(updatedEmail);
//    }
//
//    // 查询邮箱
//    @GetMapping("/email/get/{schoolName}")
//    public ResponseEntity<List<Email>> getEmails(@PathVariable String schoolName) {
//        List<Email> emails = emailDao.getEmails(schoolName);
//        return ResponseEntity.ok(emails);
//    }
//
//    // 添加网站
//    @PostMapping("/site/add/{schoolName}")
//    public ResponseEntity<Site> addSite(@PathVariable String schoolName, @RequestBody Site site) {
//        Site addedSite = siteDao.addSite(schoolName, site);
//        return ResponseEntity.ok(addedSite);
//    }
//
//    // 删除网站
//    @DeleteMapping("/site/delete/{schoolName}")
//    public ResponseEntity<Void> deleteSite(@PathVariable String schoolName, @RequestBody Site site) {
//        siteDao.deleteSite(schoolName, site);
//        return ResponseEntity.ok().build();
//    }
//
//    // 更新网站
//    @PutMapping("/site/update/{schoolName}")
//    public ResponseEntity<Site> updateSite(@PathVariable String schoolName, @RequestBody Site site) {
//        Site updatedSite = siteDao.updateSite(schoolName, site);
//        return ResponseEntity.ok(updatedSite);
//    }
//
//    // 查询网站
//    @GetMapping("/site/get/{schoolName}")
//    public ResponseEntity<List<Site>> getSites(@PathVariable String schoolName) {
//        List<Site> sites = siteDao.getSites(schoolName);
//        return ResponseEntity.ok(sites);
//    }
//}
