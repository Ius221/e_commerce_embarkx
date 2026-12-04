package com.ecommerce.sb_ecom.modules.product;

import com.ecommerce.sb_ecom.common.responses.ListResponse;
import com.ecommerce.sb_ecom.modules.product.dto.ProductRequest;
import com.ecommerce.sb_ecom.modules.product.dto.ProductResponse;
import org.springframework.stereotype.Service;

public interface ProductService {
    void createProduct(ProductRequest productRequest);

    ProductResponse findProductById(String productId);

    ListResponse<ProductResponse> findAllProducts(String search, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    void updateProduct(String productId, ProductRequest productRequest);

    void deleteProduct(String productId);
}
