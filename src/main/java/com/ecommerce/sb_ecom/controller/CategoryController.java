package com.ecommerce.sb_ecom.controller;

import com.ecommerce.sb_ecom.model.Category;
import com.ecommerce.sb_ecom.service.CategoryService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.apache.catalina.loader.ResourceEntry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("public")
@AllArgsConstructor
public class CategoryController {

    //    @Autowired
    private CategoryService categoriesService;

//    public CategoryController(CategoryService categoriesService) {
//        this.categoriesService = categoriesService;
//    }

    @GetMapping("categories")
    public ResponseEntity<List<Category>> getAllCategories() {

        List<Category> categories = categoriesService.getAllCategories();
        return ResponseEntity.ok(categories);
    }

    @PostMapping("category")
    public ResponseEntity<String> setCategory(@Valid @RequestBody Category category) {
        categoriesService.createCategory(category);
        return ResponseEntity.ok("Category added successfully");
    }

    @PutMapping("category/{categoryId}")
    public ResponseEntity<String> updateCategory(@Valid @RequestBody Category category, @PathVariable String categoryId) {
        System.out.println(categoryId + " " + category);
        try {
            categoriesService.updateCategory(category, categoryId);
            return ResponseEntity.ok("Category updated successfully");

        } catch (ResponseStatusException e) {
            return ResponseEntity.status(e.getStatusCode()).body(e.getMessage());
        }
    }

    @DeleteMapping("category/{categoryId}")
    public ResponseEntity<String> deleteCategory(@PathVariable String categoryId) {

        try {
            String categoryStatus = categoriesService.deleteCategory(categoryId);
            return new ResponseEntity<>(categoryStatus, HttpStatus.OK);
        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(e.getReason(), e.getStatusCode());
        }

    }
}
