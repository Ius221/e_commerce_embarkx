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
import payload.responses.CategoryResponseList;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("public")
@AllArgsConstructor
public class CategoryController {

    private CategoryService categoriesService;

    @GetMapping("categories")
    public ResponseEntity<CategoryResponseList> getAllCategories() {

        CategoryResponseList categories = categoriesService.getAllCategories();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("category/{categoryId}")
    public ResponseEntity<Category> findSingleCategory(@PathVariable String categoryId){
        Category fetchedCategory = this.categoriesService.findCategoryById(categoryId);
        return  new ResponseEntity<>(fetchedCategory, HttpStatusCode.valueOf(200));
    }

    @PostMapping("category")
    public ResponseEntity<String> setCategory(@Valid @RequestBody Category category) {
        categoriesService.createCategory(category);
        return ResponseEntity.ok("Category added successfully");
    }

    @PutMapping("category/{categoryId}")
    public ResponseEntity<String> updateCategory(@Valid @RequestBody Category category, @PathVariable String categoryId) {
        categoriesService.updateCategory(category, categoryId);
        return ResponseEntity.ok("Category updated successfully");
    }

    @DeleteMapping("category/{categoryId}")
    public ResponseEntity<String> deleteCategory(@PathVariable String categoryId) {
        String categoryStatus = categoriesService.deleteCategory(categoryId);
        return new ResponseEntity<>(categoryStatus, HttpStatus.OK);
    }
}
