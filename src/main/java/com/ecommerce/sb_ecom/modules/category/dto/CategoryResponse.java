package com.ecommerce.sb_ecom.modules.category.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@Data
@AllArgsConstructor
public class CategoryResponse {
    private String id;
    private String name;
    private LocalDateTime createdAt;
}
