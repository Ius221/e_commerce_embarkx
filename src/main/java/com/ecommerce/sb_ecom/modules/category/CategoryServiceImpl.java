package com.ecommerce.sb_ecom.modules.category;

import com.ecommerce.sb_ecom.common.exceptions.ApiException;
import com.ecommerce.sb_ecom.common.exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.common.responses.ListResponse;
import com.ecommerce.sb_ecom.modules.category.dto.CategoryRequest;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.ecommerce.sb_ecom.modules.category.dto.CategoryResponse;

import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    private static final Set<String> SORTABLE = Set.of("name", "createdAt", "updatedAt");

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
    public ListResponse<CategoryResponse> getAllCategories(String search, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {

        if (!SORTABLE.contains(sortBy))
            throw new ApiException("Invalid sortBy field: " + sortBy);


        Sort sortByAndOrder = sortOrder
                .equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumber, pageSize, sortByAndOrder);
        Page<Category> categoryPage = (search == null || search.isBlank())
                ? this.categoryRepository.findAll(pageDetails)
                : categoryRepository.findByNameContainingIgnoreCase(search.trim(), pageDetails);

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
    public CategoryResponse findCategoryById(String categoryId) {
        Category category = this.findById(categoryId);
        return modelMapper.map(category, CategoryResponse.class);
    }
}
