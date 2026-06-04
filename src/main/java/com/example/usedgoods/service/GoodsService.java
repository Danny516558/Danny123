package com.example.usedgoods.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.usedgoods.entity.Goods;

public interface GoodsService extends IService<Goods> {
    boolean updateStatus(Long goodsId, Integer status);
}