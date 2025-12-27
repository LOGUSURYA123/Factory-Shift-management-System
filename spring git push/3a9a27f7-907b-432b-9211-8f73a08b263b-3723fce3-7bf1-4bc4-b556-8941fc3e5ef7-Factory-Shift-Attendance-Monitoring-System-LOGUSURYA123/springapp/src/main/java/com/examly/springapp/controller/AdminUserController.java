package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.AdminUser;
import com.examly.springapp.service.AdminUserService;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/admin")
public class AdminUserController {
    
    @Autowired
    private AdminUserService adminUserService;
    
    @PostMapping("/create")
    public AdminUser createAdmin(@RequestBody AdminUser adminUser) {
        return adminUserService.createAdmin(adminUser);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<AdminUser> getAdminById(@PathVariable Long id) {
        Optional<AdminUser> admin = adminUserService.getAdminById(id);
        return admin.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public AdminUser updateAdmin(@PathVariable Long id, @RequestBody AdminUser adminUser) {
        return adminUserService.updateAdmin(id, adminUser);
    }
    
    @GetMapping
    public List<AdminUser> getAllAdmins() {
        return adminUserService.getAllAdmins();
    }
}
