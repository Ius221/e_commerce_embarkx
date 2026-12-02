package com.ecommerce.sb_ecom.modules.controller;

import com.ecommerce.sb_ecom.common.annotation.ApiMessage;
import com.ecommerce.sb_ecom.common.config.AppConstants;
import com.ecommerce.sb_ecom.common.response.EmptyPayload;
import com.ecommerce.sb_ecom.modules.model.Category;
import com.ecommerce.sb_ecom.modules.service.CategoryService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.ecommerce.sb_ecom.modules.payload.requests.CategoryDTO;
import com.ecommerce.sb_ecom.modules.payload.responses.CategoryResponseList;

import java.util.UUID;

@RestController
@RequestMapping("public")
@AllArgsConstructor
public class CategoryController {

    private CategoryService categoriesService;

    @GetMapping("categories")
    @ApiMessage("All Category fetched successfully")
    public ResponseEntity<CategoryResponseList> getAllCategories(
            @RequestParam(name = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER) Integer pageNumber,
            @RequestParam(name = "pageSize", defaultValue = AppConstants.PAGE_SIZE) Integer pageSize,
            @RequestParam(name = "sortBy", defaultValue = AppConstants.SORT_BY) String sortBy,
            @RequestParam(name = "sortOrder", defaultValue = AppConstants.SORT_ORDER) String sortOrder
    ) {
        CategoryResponseList categories = categoriesService.getAllCategories(pageNumber, pageSize, sortBy, sortOrder);
        return ResponseEntity.ok(categories);
    }

    @GetMapping("category/{categoryId}")
    @ApiMessage("Category fetched successfully")
    public ResponseEntity<Category> findSingleCategory(@PathVariable String categoryId) {
        Category fetchedCategory = this.categoriesService.findCategoryById(categoryId);

        return new ResponseEntity<>(fetchedCategory, HttpStatus.OK);
    }

    @PostMapping("category")
    @ApiMessage("Category created successfully")
    public ResponseEntity<EmptyPayload> setCategory(@Valid @RequestBody CategoryDTO categoryDto) {
        categoriesService.createCategory(categoryDto);

        return ResponseEntity.status(HttpStatus.OK).body(EmptyPayload.INSTANCE);
    }

    @PutMapping("category/{categoryId}")
    @ApiMessage("Category updated successfully")
    public ResponseEntity<EmptyPayload> updateCategory(@Valid @RequestBody CategoryDTO categoryDto, @PathVariable String categoryId) {
        categoriesService.updateCategory(categoryDto, categoryId);
        return ResponseEntity.status(HttpStatus.OK).body(EmptyPayload.INSTANCE);
    }

    @DeleteMapping("category/{categoryId}")
    @ApiMessage("Category deleted successfully")
    public ResponseEntity<EmptyPayload> deleteCategory(@PathVariable String categoryId) {
        categoriesService.deleteCategory(categoryId);
        return new ResponseEntity<>(EmptyPayload.INSTANCE, HttpStatus.OK);
    }
}
