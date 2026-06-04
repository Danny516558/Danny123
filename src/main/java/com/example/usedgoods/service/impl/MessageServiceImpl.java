package com.example.usedgoods.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.usedgoods.entity.Message;
import com.example.usedgoods.mapper.MessageMapper;
import com.example.usedgoods.service.MessageService;
import org.springframework.stereotype.Service;

@Service
public class MessageServiceImpl extends ServiceImpl<MessageMapper, Message> implements MessageService {}