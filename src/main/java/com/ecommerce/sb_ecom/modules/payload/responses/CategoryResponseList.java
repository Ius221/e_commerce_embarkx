package com.ecommerce.sb_ecom.modules.payload.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.ecommerce.sb_ecom.modules.payload.requests.CategoryDTO;
import org.springframework.data.domain.Sort;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponseList {
    private List<CategoryDTO> content;

    private Integer pageNumber;
    private Integer pageSize;
    private Long totalElements;
    private Sort sortBy;
    private Integer totalPages;
    private boolean lastPage;
}
