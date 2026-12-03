package com.ecommerce.sb_ecom.modules.product;

import com.ecommerce.sb_ecom.modules.product.dto.ProductRequest;
import org.springframework.stereotype.Service;

public interface ProductService {
    void createProduct(String categoryId, ProductRequest productRequest);
}
