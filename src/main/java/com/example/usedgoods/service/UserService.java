package com.example.usedgoods.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.usedgoods.entity.User;

public interface UserService extends IService<User> {
    User login(String username, String password);
    boolean register(User user);
    boolean auditUser(Long userId, Integer status);
}