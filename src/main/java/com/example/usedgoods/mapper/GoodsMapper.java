package com.example.usedgoods.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.usedgoods.entity.Goods;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface GoodsMapper extends BaseMapper<Goods> {}