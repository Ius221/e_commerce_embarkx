package com.ecommerce.sb_ecom.modules.category;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, String> {
    Category findByName(String name);
    Page<Category> findByNameContainingIgnoreCase(String name, Pageable pageable);

}
