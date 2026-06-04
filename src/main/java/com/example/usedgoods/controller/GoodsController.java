package com.example.usedgoods.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.usedgoods.common.Result;
import com.example.usedgoods.entity.Goods;
import com.example.usedgoods.service.GoodsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/goods")
public class GoodsController {

    @Autowired
    private GoodsService goodsService;

    // 1. 发布商品
    @PostMapping("/add")
    public Result<String> addGoods(@RequestBody Goods goods) {
        goods.setStatus(1); // 默认上架
        boolean success = goodsService.save(goods);
        return success ? Result.success("发布成功") : Result.error("发布失败");
    }

    // 2. 更新/修改商品信息
    @PutMapping("/update")
    public Result<String> updateGoods(@RequestBody Goods goods) {
        // 校验：只能修改自己的商品
        Goods oldGoods = goodsService.getById(goods.getId());
        if (!oldGoods.getUserId().equals(goods.getUserId())) {
            return Result.error("无权修改他人商品");
        }
        boolean success = goodsService.updateById(goods);
        return success ? Result.success("更新成功") : Result.error("更新失败");
    }

    // 3. 删除商品
    @DeleteMapping("/delete/{id}")
    public Result<String> deleteGoods(@PathVariable Long id, @RequestParam Long userId) {
        // 校验：只能删除自己的商品（管理员除外，此处简化：管理员逻辑可扩展userId判断）
        Goods goods = goodsService.getById(id);
        if (!goods.getUserId().equals(userId)) {
            return Result.error("无权删除他人商品");
        }
        boolean success = goodsService.removeById(id);
        return success ? Result.success("删除成功") : Result.error("删除失败");
    }

    // 4. 商品上架/下架（核心权限控制）
    @PutMapping("/status/{id}")
    public Result<String> changeStatus(@PathVariable Long id, @RequestParam Integer status, @RequestParam Long userId) {
        Goods goods = goodsService.getById(id);
        // 普通用户只能修改自己的商品，管理员可修改所有（此处假设userId=-1为管理员，可根据实际角色逻辑调整）
        if (!goods.getUserId().equals(userId) && !userId.equals(-1L)) {
            return Result.error("无权修改他人商品状态");
        }
        boolean success = goodsService.updateStatus(id, status);
        return success ? Result.success("状态修改成功") : Result.error("状态修改失败");
    }

    // 5. 展示所有上架商品 (数据展示)
    @GetMapping("/list/active")
    public Result<List<Goods>> listActive() {
        List<Goods> list = goodsService.list(new LambdaQueryWrapper<Goods>().eq(Goods::getStatus, 1));
        return Result.success(list);
    }

    // 6. 管理员展示所有商品
    @GetMapping("/list/all")
    public Result<List<Goods>> listAll() {
        return Result.success(goodsService.list());
    }

    // 新增：根据用户ID查询商品（用于普通用户查看自己的商品）
    @GetMapping("/list/user/{userId}")
    public Result<List<Goods>> listByUser(@PathVariable Long userId) {
        List<Goods> list = goodsService.list(new LambdaQueryWrapper<Goods>().eq(Goods::getUserId, userId));
        return Result.success(list);
    }
}