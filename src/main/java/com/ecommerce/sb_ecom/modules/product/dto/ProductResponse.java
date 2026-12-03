package com.ecommerce.sb_ecom.modules.product.dto;

import com.ecommerce.sb_ecom.modules.category.dto.CategoryResponse;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponse {
    private String id;
    private String name;
    private String description;
    private Integer quantity;
    private Integer discount;
    private Double price;
    private CategoryResponse categoryResponse;
}
