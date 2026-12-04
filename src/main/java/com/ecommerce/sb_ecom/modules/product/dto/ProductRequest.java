package com.ecommerce.sb_ecom.modules.product.dto;

import com.ecommerce.sb_ecom.modules.category.Category;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProductRequest {

    @NotBlank(message = "Product name must not be blank", groups = OnCreate.class)
    @Size(min = 3, max = 100,
            message = "Product name must be between 3-100 characters",
            groups = {OnCreate.class, OnUpdate.class}
    )
    private String name;

    @NotBlank(message = "Product description must not be blank", groups = OnCreate.class)
    @Size(min = 10, max = 500,
            message = "Product description must be between 10-500 characters",
            groups = {OnCreate.class, OnUpdate.class}
    )
    private String description;

    @NotNull(message = "Product quantity is required", groups = OnCreate.class)
    @Min(value = 10,
            message = "Minimum quantity must be 10",
            groups = {OnCreate.class, OnUpdate.class}
    )
    @Max(value = 1000,
            message = "Maximum quantity must be 1000",
            groups = {OnCreate.class, OnUpdate.class}
    )
    private Integer quantity;

    @DecimalMin(value = "0.0", inclusive = false,
            message = "Special price must be greater than 0",
            groups = {OnCreate.class, OnUpdate.class}
    )
    private Integer discount;

    @NotNull(message = "Product price is required", groups = OnCreate.class)
    @DecimalMin(value = "0.0", inclusive = false,
            message = "Product price must be greater than 0",
            groups = {OnCreate.class, OnUpdate.class}
    )
    private Double price;

    @NotNull(message = "Category id is required", groups = OnCreate.class)
    private String categoryId;
}