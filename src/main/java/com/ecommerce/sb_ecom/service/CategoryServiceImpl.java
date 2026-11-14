package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.exceptions.ApiException;
import com.ecommerce.sb_ecom.exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.model.Category;
import com.ecommerce.sb_ecom.repository.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import payload.responses.CategoryResponseList;
import payload.requests.CategoryDTO;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private CategoryRepository categoryRepository;
    private ModelMapper modelMapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, ModelMapper modelMapper) {
        this.categoryRepository = categoryRepository;
        this.modelMapper = modelMapper;
    }

    public Category findById(String categoryId) {
        return categoryRepository
                .findById(categoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category", "CategoryId", categoryId));
    }

    @Override
    public CategoryResponseList getAllCategories() {

        List<Category> allCategories = categoryRepository.findAll();

        List<CategoryDTO> categoryResponseSingles =
                allCategories
                        .stream()
                        .map(category ->
                                modelMapper
                                        .map(category, CategoryDTO.class))
                        .toList();

        CategoryResponseList list = new CategoryResponseList();
        list.setContent(categoryResponseSingles);
        return list;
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
