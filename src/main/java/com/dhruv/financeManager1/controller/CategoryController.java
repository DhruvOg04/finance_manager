package com.dhruv.financeManager1.controller;


import com.dhruv.financeManager1.model.Category;
import com.dhruv.financeManager1.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public ResponseEntity<Category> addCategory(@RequestBody Category category) {
        return ResponseEntity.ok(categoryService.addCategory(category));
    }

    @GetMapping("/user/email/{email}")
    public ResponseEntity<List<Category>> getUserCategories(@PathVariable String email) {
        return ResponseEntity.ok(categoryService.getUserCategories(email));
    }
}
