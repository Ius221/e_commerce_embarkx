package com.ecommerce.sb_ecom.modules.product;

import com.ecommerce.sb_ecom.common.annotation.ApiMessage;
import com.ecommerce.sb_ecom.common.responses.EmptyPayload;
import com.ecommerce.sb_ecom.common.responses.ListResponse;
import com.ecommerce.sb_ecom.modules.product.dto.ProductRequest;
import com.ecommerce.sb_ecom.modules.product.dto.ProductResponse;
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
    @ApiMessage("Product added successfully")
    public ResponseEntity<EmptyPayload> addProduct(@PathVariable String categoryId, @Valid @RequestBody ProductRequest productRequest) {
        productService.createProduct(categoryId, productRequest);
        return new ResponseEntity<>(HttpStatusCode.valueOf(200));
    }

    @GetMapping("public/product/{productId}")
    @ApiMessage("Product fetched successfully")
    public ResponseEntity<ProductResponse> showSingleProduct(@PathVariable String productId){
        ProductResponse productResponse = productService.findProductById(productId);
        return ResponseEntity.status(200).body(productResponse);
    }

    @GetMapping("public/products")
    @ApiMessage("All Product List")
    public ResponseEntity<ListResponse<ProductResponse>> allProductsList(){
        ListResponse<ProductResponse> productResponseListResponse = productService.findAllProducts();
        return ResponseEntity.status(200).body(productResponseListResponse);
    }
}
