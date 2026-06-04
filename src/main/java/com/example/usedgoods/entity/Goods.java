package com.example.usedgoods.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Goods {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String description;
    private BigDecimal price;
    private Integer status; // 0-下架, 1-上架
    private Long userId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String imageUrl; // 新增：商品图片URL字段
}