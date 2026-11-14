package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.model.Category;

import java.util.List;

public interface CategoryService {

    List<Category> getAllCategories();

    void createCategory(Category category);

    String deleteCategory(String categoryId);

    void updateCategory(Category category, String categoryId);

    Category findCategoryById(String CategoryId);
}
