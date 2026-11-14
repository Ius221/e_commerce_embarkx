package com.ecommerce.sb_ecom.payload.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.ecommerce.sb_ecom.payload.requests.CategoryDTO;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponseList {
    private List<CategoryDTO> content;
}
