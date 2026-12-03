package com.ecommerce.sb_ecom.modules.product;

import com.ecommerce.sb_ecom.common.responses.EmptyPayload;
import com.ecommerce.sb_ecom.modules.product.dto.ProductRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api")
@AllArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("admin/categories/{categoryId}/product")
    public ResponseEntity<EmptyPayload> addProduct(@PathVariable String categoryId, @Valid @RequestBody ProductRequest productRequest) {
        productService.createProduct(categoryId, productRequest);
        return new ResponseEntity<>(HttpStatusCode.valueOf(200));
    }
}
