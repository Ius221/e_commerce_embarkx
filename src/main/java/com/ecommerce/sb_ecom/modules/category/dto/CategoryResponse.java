package com.ecommerce.sb_ecom.modules.category.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@AllArgsConstructor
public class CategoryResponse {
    private String categoryId;
    private String categoryName;
}
