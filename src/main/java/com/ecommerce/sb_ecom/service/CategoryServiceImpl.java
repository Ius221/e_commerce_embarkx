package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.exceptions.ApiException;
import com.ecommerce.sb_ecom.exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.model.Category;
import com.ecommerce.sb_ecom.repository.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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

    private Category findByName(String categoryName) {
        return this.categoryRepository.findByCategoryName(categoryName);
    }

    @Override
    public CategoryResponseList getAllCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {
        Sort sortByAndOrder = sortOrder
                .equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumber, pageSize, sortByAndOrder);
        Page<Category> categoryPage = this.categoryRepository.findAll(pageDetails);

        List<Category> allCategories = categoryPage.getContent();

        List<CategoryDTO> categoryResponseSingles =
                allCategories
                        .stream()
                        .map(category ->
                                modelMapper
                                        .map(category, CategoryDTO.class))
                        .toList();

        CategoryResponseList list = new CategoryResponseList();
        list.setContent(categoryResponseSingles);
        list.setPageNumber(categoryPage.getNumber());
        list.setPageSize(categoryPage.getSize());
        list.setTotalElements(categoryPage.getTotalElements());
        list.setSortBy(categoryPage.getSort());
        list.setTotalPages(categoryPage.getTotalPages());
        list.setLastPage(categoryPage.isLast());
        return list;
    }

    @Override
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        Category category = modelMapper.map(categoryDTO, Category.class);
        Category categoryName = this.findByName(category.getCategoryName());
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
    public void updateCategory(CategoryDTO categoryDto, String categoryId) {
        Category category = modelMapper.map(categoryDto, Category.class);
        Category fetchedCategory = findById(categoryId);

        Category categoryName = this.findByName(category.getCategoryName());
        if (categoryName != null) throw new ApiException("category already present with the given name");

        fetchedCategory.setCategoryName(category.getCategoryName());
        categoryRepository.save(fetchedCategory);
    }

    @Override
    public Category findCategoryById(String categoryId) {
        return (this.findById(categoryId));
    }
}
