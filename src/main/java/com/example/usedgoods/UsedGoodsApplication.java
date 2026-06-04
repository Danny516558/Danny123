package com.example.usedgoods;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.usedgoods.mapper")
public class UsedGoodsApplication {
    public static void main(String[] args) {
        SpringApplication.run(UsedGoodsApplication.class, args);
    }
}