package com.example.usedgoods.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.usedgoods.common.Result;
import com.example.usedgoods.entity.Message;
import com.example.usedgoods.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/message")
public class MessageController {

    @Autowired
    private MessageService messageService;

    // 1. 发表留言
    @PostMapping("/add")
    public Result<String> add(@RequestBody Message message) {
        boolean success = messageService.save(message);
        return success ? Result.success("发布成功") : Result.error("发布失败");
    }

    // 2. 根据商品获取所有留言
    @GetMapping("/goods/{goodsId}")
    public Result<List<Message>> getByGoods(@PathVariable Long goodsId) {
        List<Message> messages = messageService.list(
                new LambdaQueryWrapper<Message>()
                        .eq(Message::getGoodsId, goodsId)
                        .orderByDesc(Message::getCreateTime));
        return Result.success(messages);
    }

    // 3. 删除留言
    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Long id) {
        boolean success = messageService.removeById(id);
        return success ? Result.success("留言删除成功") : Result.error("删除失败");
    }
}