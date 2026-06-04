package com.example.usedgoods.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.usedgoods.entity.Goods;
import com.example.usedgoods.entity.Orders;
import com.example.usedgoods.mapper.GoodsMapper;
import com.example.usedgoods.mapper.OrdersMapper;
import com.example.usedgoods.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrdersServiceImpl extends ServiceImpl<OrdersMapper, Orders> implements OrdersService {

    @Autowired
    private GoodsMapper goodsMapper;

    @Override
    @Transactional
    public boolean createOrder(Orders order) {
        Goods goods = goodsMapper.selectById(order.getGoodsId());
        if (goods == null || goods.getStatus() != 1) {
            throw new RuntimeException("商品不可交易或不存在");
        }
        // 锁定商品：设置为下架状态 (代表已被预订或买走)
        goods.setStatus(0);
        goodsMapper.updateById(goods);

        order.setSellerId(goods.getUserId());
        order.setPrice(goods.getPrice());
        order.setStatus(0); // 未付款状态
        return save(order);
    }

    @Override
    public boolean updateOrderStatus(Long orderId, Integer status) {
        Orders order = getById(orderId);
        if (order != null) {
            order.setStatus(status);
            return updateById(order);
        }
        return false;
    }
}