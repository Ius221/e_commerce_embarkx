package com.ecommerce.sb_ecom.modules.product.dto;

import com.ecommerce.sb_ecom.modules.category.Category;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {

    @NotBlank(message = "Product name must not be blank")
    @Size(min = 3, max = 100,
            message = "Product name must be between 3-100 characters")
    private String name;

    @NotBlank(message = "Product description must not be blank")
    @Size(min = 10, max = 500,
            message = "Product description must be between 10-500 characters")
    private String description;

    @NotNull(message = "Product quantity is required")
    @Min(value = 10, message = "Minimum quantity must be 10")
    @Max(value = 1000, message = "Maximum quantity must be 1000")
    private Integer quantity;

    @DecimalMin(value = "0.0", inclusive = false,
            message = "Special price must be greater than 0")
    private Integer discount;

    @NotNull(message = "Product price is required")
    @DecimalMin(value = "0.0", inclusive = false,
            message = "Product price must be greater than 0")
    private Double price;
}