package com.ecommerce.sb_ecom.modules.product;

import com.ecommerce.sb_ecom.common.annotation.ApiMessage;
import com.ecommerce.sb_ecom.common.configs.AppConstants;
import com.ecommerce.sb_ecom.common.responses.EmptyPayload;
import com.ecommerce.sb_ecom.common.responses.ListResponse;
import com.ecommerce.sb_ecom.modules.product.dto.OnCreate;
import com.ecommerce.sb_ecom.modules.product.dto.OnUpdate;
import com.ecommerce.sb_ecom.modules.product.dto.ProductRequest;
import com.ecommerce.sb_ecom.modules.product.dto.ProductResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api")
@AllArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("admin/product")
    @ApiMessage("Product added successfully")
    public ResponseEntity<EmptyPayload> addProduct(@Validated(OnCreate.class) @RequestBody ProductRequest productRequest) {
        productService.createProduct(productRequest);
        return new ResponseEntity<>(HttpStatusCode.valueOf(200));
    }

    @GetMapping("public/product/{productId}")
    @ApiMessage("Product fetched successfully")
    public ResponseEntity<ProductResponse> findSingleProduct(
            @PathVariable String productId
    ) {
        ProductResponse productResponse = productService.findProductById(productId);
        return ResponseEntity.status(200).body(productResponse);
    }

    @GetMapping("public/products")
    @ApiMessage("All Product List")
    public ResponseEntity<ListResponse<ProductResponse>> findAllProducts(
            @RequestParam(name = "search", required = false) String search,
            @RequestParam(name = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER) Integer pageNumber,
            @RequestParam(name = "pageSize", defaultValue = AppConstants.PAGE_SIZE) Integer pageSize,
            @RequestParam(name = "sortBy", defaultValue = AppConstants.SORT_BY) String sortBy,
            @RequestParam(name = "sortOrder", defaultValue = AppConstants.SORT_ORDER) String sortOrder
    ) {
        ListResponse<ProductResponse> productResponseListResponse = productService.findAllProducts(search, pageNumber, pageSize, sortBy, sortOrder);
        return ResponseEntity.status(200).body(productResponseListResponse);
    }

    @PutMapping("admin/product/{productId}")
    @ApiMessage("Product updated successfully")
    public ResponseEntity<EmptyPayload> updateSingleProduct(
            @PathVariable("productId") String productId,
            @Validated(OnUpdate.class) @RequestBody ProductRequest productRequest
    ) {
        productService.updateProduct(productId, productRequest);
        return ResponseEntity.status(200).body(null);
    }

    @DeleteMapping("admin/product/{productId}")
    @ApiMessage("Product deleted successfully")
    public ResponseEntity<EmptyPayload> deleteSingleProduct(
            @PathVariable("productId") String productId
    ){
        productService.deleteProduct(productId);
        return ResponseEntity.status(200).body(null);
    }
}
