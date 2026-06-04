package com.example.usedgoods.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.usedgoods.entity.User;
import com.example.usedgoods.mapper.UserMapper;
import com.example.usedgoods.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User login(String username, String password) {
        return getOne(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, username)
                .eq(User::getPassword, password));
    }

    @Override
    public boolean register(User user) {
        // 检查用户名是否存在
        long count = count(new LambdaQueryWrapper<User>().eq(User::getUsername, user.getUsername()));
        if (count > 0) {
            return false;
        }
        user.setRole("USER");
        user.setStatus(0); // 默认待审核
        return save(user);
    }

    @Override
    public boolean auditUser(Long userId, Integer status) {
        User user = getById(userId);
        if (user != null) {
            user.setStatus(status);
            return updateById(user);
        }
        return false;
    }
}