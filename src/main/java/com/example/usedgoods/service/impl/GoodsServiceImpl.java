package com.example.usedgoods.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.usedgoods.entity.Goods;
import com.example.usedgoods.mapper.GoodsMapper;
import com.example.usedgoods.service.GoodsService;
import org.springframework.stereotype.Service;

@Service
public class GoodsServiceImpl extends ServiceImpl<GoodsMapper, Goods> implements GoodsService {
    @Override
    public boolean updateStatus(Long goodsId, Integer status) {
        Goods goods = getById(goodsId);
        if (goods != null) {
            goods.setStatus(status);
            return updateById(goods);
        }
        return false;
    }
}