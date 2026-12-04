package com.ecommerce.sb_ecom.modules.product;

import com.ecommerce.sb_ecom.common.exceptions.ApiException;
import com.ecommerce.sb_ecom.common.exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.common.responses.ListResponse;
import com.ecommerce.sb_ecom.modules.category.Category;
import com.ecommerce.sb_ecom.modules.category.CategoryRepository;
import com.ecommerce.sb_ecom.modules.category.dto.CategoryResponse;
import com.ecommerce.sb_ecom.modules.product.dto.ProductRequest;
import com.ecommerce.sb_ecom.modules.product.dto.ProductResponse;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService {

    private static final Set<String> SORTABLE = Set.of("category.name", "name", "description", "quantity", "discount", "price", "createdAt", "updatedAt");

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public void createProduct(ProductRequest productRequest) {
        Category category = categoryRepository.findById(productRequest.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId"));
        Product product = modelMapper.map(productRequest, Product.class);
        product.setCategory(category);

        productRepository.save(product);
    }

    @Override
    public ProductResponse findProductById(String productId) {
        Product product = productRepository.findById(productId).orElseThrow(() -> new ResourceNotFoundException("product", "product id"));
        CategoryResponse categoryResponse = modelMapper.map(product.getCategory(), CategoryResponse.class);

        ProductResponse productResponse = modelMapper.map(product, ProductResponse.class);
        productResponse.setCategoryResponse(categoryResponse);
        return productResponse;
    }

    @Override
    public ListResponse<ProductResponse> findAllProducts(String search, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {

        if (!SORTABLE.contains(sortBy))
            throw new ApiException("Invalid sortBy field: " + sortBy);

        Sort sortByAndOrder = sortOrder
                .equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(pageNumber, pageSize, sortByAndOrder);

        Page<Product> productPage = (search == null || search.isBlank())
                ? productRepository.findAll(pageable)
                : productRepository.search(search.trim(), pageable);

        List<ProductResponse> productResponseListResponse =
                productPage.stream()
                        .map(product -> {
                            ProductResponse productResponse = modelMapper.map(product, ProductResponse.class);
                            CategoryResponse categoryResponse = modelMapper.map(product.getCategory(), CategoryResponse.class);

                            productResponse.setCategoryResponse(categoryResponse);
                            return productResponse;
                        })
                        .toList();
        ListResponse<ProductResponse> response = new ListResponse<>();
        response.setContent(productResponseListResponse);
        response.setPageNumber(productPage.getNumber());
        response.setPageSize(productPage.getSize());
        response.setTotalElements(productPage.getTotalElements());
        response.setSortBy(productPage.getSort());
        response.setTotalPages(productPage.getTotalPages());
        response.setLastPage(productPage.isLast());
        return response;
    }

    @Override
    public void updateProduct(String productId, ProductRequest productRequest) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "productId"));

        if (productRequest.getName() != null) product.setName(productRequest.getName());
        if (productRequest.getDescription() != null) product.setDescription(productRequest.getDescription());
        if (productRequest.getQuantity() != null) product.setQuantity(productRequest.getQuantity());
        if (productRequest.getDiscount() != null) product.setDiscount(productRequest.getDiscount());
        if (productRequest.getPrice() != null) product.setPrice(productRequest.getPrice());

        if (productRequest.getCategoryId() != null) {
            Category category = categoryRepository.findById(productRequest.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId"));
            product.setCategory(category);
        }

        productRepository.save(product);
    }

    @Override
    public void deleteProduct(String productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "productId"));

        productRepository.delete(product);
    }

}
