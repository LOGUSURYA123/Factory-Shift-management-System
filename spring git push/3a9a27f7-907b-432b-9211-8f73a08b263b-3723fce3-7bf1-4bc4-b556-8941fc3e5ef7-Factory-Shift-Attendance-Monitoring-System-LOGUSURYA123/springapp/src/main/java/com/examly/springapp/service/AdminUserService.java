package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;
import java.util.List;
import java.util.Optional;

@Service
public class AdminUserService {
    
    @Autowired
    private AdminUserRepository adminUserRepository;
    
    public AdminUser createAdmin(AdminUser adminUser) {
        return adminUserRepository.save(adminUser);
    }
    
    public Optional<AdminUser> getAdminById(Long id) {
        return adminUserRepository.findById(id);
    }
    
    public AdminUser updateAdmin(Long id, AdminUser adminUser) {
        adminUser.setId(id);
        return adminUserRepository.save(adminUser);
    }
    
    public List<AdminUser> getAllAdmins() {
        return adminUserRepository.findAll();
    }
}
