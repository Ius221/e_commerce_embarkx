package com.ecommerce.sb_ecom.modules.product;

import com.ecommerce.sb_ecom.common.exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.common.responses.ListResponse;
import com.ecommerce.sb_ecom.modules.category.Category;
import com.ecommerce.sb_ecom.modules.category.CategoryRepository;
import com.ecommerce.sb_ecom.modules.category.dto.CategoryResponse;
import com.ecommerce.sb_ecom.modules.product.dto.ProductRequest;
import com.ecommerce.sb_ecom.modules.product.dto.ProductResponse;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public void createProduct(String categoryId, ProductRequest productRequest) {
        System.out.println(productRequest);
        Product product = modelMapper.map(productRequest, Product.class);
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId"));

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
    public ListResponse<ProductResponse> findAllProducts() {
        List<Product> productList = productRepository.findAll();
        List<ProductResponse> productResponseListResponse =
                productList.stream()
                        .map(product -> {
                            ProductResponse productResponse = modelMapper.map(product, ProductResponse.class);
                            CategoryResponse categoryResponse = modelMapper.map(product.getCategory(), CategoryResponse.class);

                            productResponse.setCategoryResponse(categoryResponse);
                            return productResponse;
                        })
                        .toList();
        ListResponse<ProductResponse> response = new ListResponse<>();
        response.setContent(productResponseListResponse);
        return response;
    }
}
