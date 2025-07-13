package com.cfinance.CFinance.controllers;


import com.cfinance.CFinance.dtos.output.CategoryOutputDTO;
import com.cfinance.CFinance.services.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<List<CategoryOutputDTO>> getAllCategoryList() {
        return ResponseEntity.ok().body(categoryService.getAllCategory().stream().map(el -> new ModelMapper().map(el, CategoryOutputDTO.class)).toList());
    }

}
