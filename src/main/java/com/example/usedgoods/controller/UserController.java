package com.example.usedgoods.controller;

import com.example.usedgoods.common.Result;
import com.example.usedgoods.entity.User;
import com.example.usedgoods.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    // 1. 注册接口
    @PostMapping("/register")
    public Result<String> register(@RequestBody User user) {
        boolean success = userService.register(user);
        if (success) {
            return Result.success("注册成功，请等待管理员审核");
        }
        return Result.error("注册失败，用户名可能已存在");
    }

    // 2. 登录接口
    @PostMapping("/login")
    public Result<User> login(@RequestBody User loginUser) {
        User user = userService.login(loginUser.getUsername(), loginUser.getPassword());
        if (user == null) {
            return Result.error("用户名或密码错误");
        }
        if (user.getStatus() == 0) {
            return Result.error("账户审核中，无法登录");
        }
        if (user.getStatus() == 2) {
            return Result.error("账户审核被拒绝，无法登录");
        }
        return Result.success(user);
    }

    // 3. 审核用户 (管理员权限)
    @PutMapping("/audit/{id}")
    public Result<String> audit(@PathVariable Long id, @RequestParam Integer status) {
        boolean success = userService.auditUser(id, status);
        return success ? Result.success("审核操作成功") : Result.error("审核操作失败");
    }

    // 4. 获取所有用户列表 (管理员数据展示)
    @GetMapping("/list")
    public Result<List<User>> list() {
        return Result.success(userService.list());
    }
}