package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.model.Category;
import payload.responses.CategoryResponseList;

import java.util.List;

public interface CategoryService {

    CategoryResponseList getAllCategories();

    void createCategory(Category category);

    String deleteCategory(String categoryId);

    void updateCategory(Category category, String categoryId);

    Category findCategoryById(String CategoryId);
}
