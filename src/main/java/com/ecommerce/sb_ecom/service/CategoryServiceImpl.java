package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.exceptions.ApiException;
import com.ecommerce.sb_ecom.exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.model.Category;
import com.ecommerce.sb_ecom.repository.CategoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {

    private CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category findById(String categoryId) {
        return categoryRepository
                .findById(categoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category", "CategoryId", categoryId));
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public void createCategory(Category category) {
        Category savedCategory = this.categoryRepository.findByCategoryName(category.getCategoryName());
        if (savedCategory != null) throw new ApiException("category already present with the given name");
        categoryRepository.save(category);
    }

    @Override
    public String deleteCategory(String categoryId) {
        Category category = findById(categoryId);

        categoryRepository.delete(category);
        return "Category removed successfully";
    }

    @Override
    public void updateCategory(Category category, String categoryId) {
        Category fetchedCategory = findById(categoryId);

        fetchedCategory.setCategoryName(category.getCategoryName());
        categoryRepository.save(fetchedCategory);
    }

    @Override
    public Category findCategoryById(String categoryId) {
        return (this.findById(categoryId));
    }
}
