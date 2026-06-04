package com.example.usedgoods.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.usedgoods.entity.Orders;

public interface OrdersService extends IService<Orders> {
    boolean createOrder(Orders order);
    boolean updateOrderStatus(Long orderId, Integer status);
}
