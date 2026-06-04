package com.example.usedgoods.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("orders") // 'orders' 是 SQL 保留字，强制指定映射
public class Orders {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long goodsId;
    private Long buyerId;
    private Long sellerId;
    private BigDecimal price;
    private Integer status; // 0-未付款, 1-已付款, 2-已发货, 3-已完成, 4-已取消
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}