package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.exceptions.ApiException;
import com.ecommerce.sb_ecom.exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.model.Category;
import com.ecommerce.sb_ecom.repository.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.ecommerce.sb_ecom.payload.responses.CategoryResponseList;
import com.ecommerce.sb_ecom.payload.requests.CategoryDTO;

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
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        Category category = modelMapper.map(categoryDTO, Category.class);
        Category categoryName = this.categoryRepository.findByCategoryName(category.getCategoryName());
        if (categoryName != null) throw new ApiException("category already present with the given name");

        Category savedCategory = categoryRepository.save(category);
        return modelMapper.map(savedCategory, CategoryDTO.class);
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
