package com.ecommerce.sb_ecom.modules.payload.requests;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@AllArgsConstructor
public class CategoryDTO {
    private String categoryId;
    private String categoryName;
}
