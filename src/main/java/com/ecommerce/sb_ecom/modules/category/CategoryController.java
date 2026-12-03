package com.ecommerce.sb_ecom.modules.category;

import com.ecommerce.sb_ecom.common.annotation.ApiMessage;
import com.ecommerce.sb_ecom.common.configs.AppConstants;
import com.ecommerce.sb_ecom.common.responses.EmptyPayload;
import com.ecommerce.sb_ecom.common.responses.ListResponse;
import com.ecommerce.sb_ecom.modules.category.dto.CategoryRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.ecommerce.sb_ecom.modules.category.dto.CategoryResponse;

@RestController
@RequestMapping("api/public")
@AllArgsConstructor
public class CategoryController {

    private CategoryService categoriesService;

    @GetMapping("categories")
    @ApiMessage("All Category fetched successfully")
    public ResponseEntity<ListResponse<CategoryResponse>> findAllCategories(
            @RequestParam(name = "search", required = false) String search,
            @RequestParam(name = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER) Integer pageNumber,
            @RequestParam(name = "pageSize", defaultValue = AppConstants.PAGE_SIZE) Integer pageSize,
            @RequestParam(name = "sortBy", defaultValue = AppConstants.SORT_BY) String sortBy,
            @RequestParam(name = "sortOrder", defaultValue = AppConstants.SORT_ORDER) String sortOrder
    ) {
        ListResponse<CategoryResponse> categories = categoriesService.getAllCategories(search, pageNumber, pageSize, sortBy, sortOrder);
        return ResponseEntity.ok(categories);
    }

    @GetMapping("category/{categoryId}")
    @ApiMessage("Category fetched successfully")
    public ResponseEntity<CategoryResponse> findSingleCategory(@PathVariable String categoryId) {
        CategoryResponse categoryResponse = this.categoriesService.findCategoryById(categoryId);
        return new ResponseEntity<>(categoryResponse, HttpStatus.OK);
    }

    @PostMapping("category")
    @ApiMessage("Category created successfully")
    public ResponseEntity<EmptyPayload> setCategory(@Valid @RequestBody CategoryRequest categoryRequest) {
        categoriesService.createCategory(categoryRequest);
        return ResponseEntity.status(HttpStatus.OK).body(EmptyPayload.INSTANCE);
    }

    @PutMapping("category/{categoryId}")
    @ApiMessage("Category updated successfully")
    public ResponseEntity<EmptyPayload> updateCategory(@Valid @RequestBody CategoryRequest categoryRequest, @PathVariable String categoryId) {
        categoriesService.updateCategory(categoryRequest, categoryId);
        return ResponseEntity.status(HttpStatus.OK).body(EmptyPayload.INSTANCE);
    }

    @DeleteMapping("category/{categoryId}")
    @ApiMessage("Category deleted successfully")
    public ResponseEntity<EmptyPayload> deleteCategory(@PathVariable String categoryId) {
        categoriesService.deleteCategory(categoryId);
        return new ResponseEntity<>(EmptyPayload.INSTANCE, HttpStatus.OK);
    }
}
