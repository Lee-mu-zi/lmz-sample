package com.leemuzi.mybatis.controller;

import com.leemuzi.mybatis.mapper.MybatisSampleMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class MybatisSampleController {

    @Resource
    private MybatisSampleMapper mybatisSampleMapper;

    @GetMapping("/count")
    public String count() {
        int count = mybatisSampleMapper.count();
        String res = "获取到结果是: " + count;
        return res;
    }

}

