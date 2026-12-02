package com.ecommerce.sb_ecom.modules.category;

import com.ecommerce.sb_ecom.common.exceptions.ApiException;
import com.ecommerce.sb_ecom.common.exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.common.responses.ListResponse;
import com.ecommerce.sb_ecom.modules.category.dto.CategoryRequest;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.ecommerce.sb_ecom.modules.category.dto.CategoryResponse;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, ModelMapper modelMapper) {
        this.categoryRepository = categoryRepository;
        this.modelMapper = modelMapper;
    }

    public Category findById(String categoryId) {
        return categoryRepository
                .findById(categoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category", "CategoryId"));
    }

    private Category findByName(String categoryName) {
        return this.categoryRepository.findByName(categoryName);
    }

    @Override
    public ListResponse<CategoryResponse> getAllCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {
        Sort sortByAndOrder = sortOrder
                .equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumber, pageSize, sortByAndOrder);
        Page<Category> categoryPage = this.categoryRepository.findAll(pageDetails);

        List<Category> allCategories = categoryPage.getContent();

        List<CategoryResponse> categoryResponseSingles =
                allCategories
                        .stream()
                        .map(category ->
                                modelMapper
                                        .map(category, CategoryResponse.class))
                        .toList();

        ListResponse<CategoryResponse> list = new ListResponse<>();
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
    public void createCategory(CategoryRequest categoryRequest) {
        Category category = modelMapper.map(categoryRequest, Category.class);
        Category categoryName = this.findByName(category.getName());
        if (categoryName != null) throw new ApiException("category already present with the given name");

        categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(String categoryId) {
        Category category = findById(categoryId);

        categoryRepository.delete(category);
    }

    @Override
    public void updateCategory(CategoryRequest categoryRequest, String categoryId) {
        Category category = modelMapper.map(categoryRequest, Category.class);
        Category fetchedCategory = findById(categoryId);

        Category categoryName = this.findByName(category.getName());
        if (categoryName != null) throw new ApiException("category already present with the given name");

        fetchedCategory.setName(category.getName());
        categoryRepository.save(fetchedCategory);
    }

    @Override
    public Category findCategoryById(String categoryId) {
        return (this.findById(categoryId));
    }
}
