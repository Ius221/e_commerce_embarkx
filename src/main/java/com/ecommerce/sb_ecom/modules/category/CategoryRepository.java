package com.ecommerce.sb_ecom.modules.category;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, String> {
    Category findByName(String categoryName);
}
