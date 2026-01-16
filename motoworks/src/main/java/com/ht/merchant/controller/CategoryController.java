package com.ht.merchant.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ht.merchant.entity.Banner;
import com.ht.merchant.entity.Category;
import com.ht.merchant.service.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author ${author}
 * @since 2025-12-03
 */
@RestController
@RequestMapping("/merchant/category")
public class CategoryController {


    @Autowired
    private ICategoryService categoryService;

    /**
     * 分类
     * @return
     * @throws Exception
     */
    @GetMapping("/list")
    public List<Category> list() throws Exception {
        LambdaQueryWrapper<Category> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Category::getStatus,"1");
        queryWrapper.orderByAsc(Category::getSort);
        return categoryService.list(queryWrapper);
    }


}

