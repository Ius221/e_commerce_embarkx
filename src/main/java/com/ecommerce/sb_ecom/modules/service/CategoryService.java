package com.ecommerce.sb_ecom.modules.service;

import com.ecommerce.sb_ecom.modules.model.Category;
import com.ecommerce.sb_ecom.modules.payload.requests.CategoryDTO;
import com.ecommerce.sb_ecom.modules.payload.responses.CategoryResponseList;

public interface CategoryService {

    CategoryResponseList getAllCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    void createCategory(CategoryDTO category);

    void deleteCategory(String categoryId);

    void updateCategory(CategoryDTO categoryDto, String categoryId);

    Category findCategoryById(String CategoryId);
}
