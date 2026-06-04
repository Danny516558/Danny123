package com.example.usedgoods.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class User {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String username;
    private String password;
    private String role; // USER, ADMIN
    private Integer status; // 0-待审核, 1-通过, 2-拒绝
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}