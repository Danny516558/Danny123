package com.example.usedgoods.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Message {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long goodsId;
    private Long senderId;
    private String content;
    private LocalDateTime createTime;
}