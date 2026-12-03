package com.ecommerce.sb_ecom.modules.category.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CategoryRequest {
    @NotEmpty(message = "Category Name must not be blank")
    @NotBlank(message = "Category Name must not be blank")
    @Size(min = 3, max = 20, message = "Category name must between 3-20")
    String name;
}
