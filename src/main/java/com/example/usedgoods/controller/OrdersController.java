package com.example.usedgoods.controller;

import com.example.usedgoods.common.Result;
import com.example.usedgoods.entity.Orders;
import com.example.usedgoods.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/order")
public class OrdersController {

    @Autowired
    private OrdersService ordersService;

    // 1. 购买商品 (创建订单)
    @PostMapping("/create")
    public Result<String> create(@RequestBody Orders order) {
        try {
            boolean success = ordersService.createOrder(order);
            return success ? Result.success("下单成功，请尽快付款") : Result.error("下单失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 2. 修改订单状态 (发货、确认收货、取消订单)
    @PutMapping("/status/{id}")
    public Result<String> changeStatus(@PathVariable Long id, @RequestParam Integer status) {
        boolean success = ordersService.updateOrderStatus(id, status);
        return success ? Result.success("更新状态成功") : Result.error("更新失败");
    }

    // 3. 查询订单（权限控制：管理员看全部，普通用户看自己的）
    @GetMapping("/list")
    public Result<List<Orders>> list(@RequestParam(required = false) Long userId, @RequestParam(required = false) String role) {
        List<Orders> allOrders = ordersService.list();
        if ("ADMIN".equals(role)) {
            // 管理员返回所有订单
            return Result.success(allOrders);
        } else if (userId != null) {
            // 普通用户返回自己的订单（买家或卖家）
            List<Orders> userOrders = allOrders.stream()
                    .filter(order -> order.getBuyerId().equals(userId) || order.getSellerId().equals(userId))
                    .collect(Collectors.toList());
            return Result.success(userOrders);
        } else {
            return Result.error("参数异常");
        }
    }
}