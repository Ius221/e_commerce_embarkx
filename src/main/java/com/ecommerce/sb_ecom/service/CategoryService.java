package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.model.Category;
import com.ecommerce.sb_ecom.payload.requests.CategoryDTO;
import com.ecommerce.sb_ecom.payload.responses.CategoryResponseList;

public interface CategoryService {

    CategoryResponseList getAllCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    CategoryDTO createCategory(CategoryDTO category);

    String deleteCategory(String categoryId);

    void updateCategory(CategoryDTO categoryDto, String categoryId);

    Category findCategoryById(String CategoryId);
}
