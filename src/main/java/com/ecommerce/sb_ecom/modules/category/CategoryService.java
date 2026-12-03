package com.ecommerce.sb_ecom.modules.category;

import com.ecommerce.sb_ecom.common.responses.ListResponse;
import com.ecommerce.sb_ecom.modules.category.dto.CategoryRequest;
import com.ecommerce.sb_ecom.modules.category.dto.CategoryResponse;

public interface CategoryService {

    ListResponse<CategoryResponse> getAllCategories(String search, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    void createCategory(CategoryRequest categoryRequest);

    void deleteCategory(String categoryId);

    void updateCategory(CategoryRequest categoryRequest, String categoryId);

    CategoryResponse findCategoryById(String CategoryId);
}
