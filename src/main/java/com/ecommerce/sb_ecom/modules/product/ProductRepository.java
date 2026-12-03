package com.ecommerce.sb_ecom.modules.product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, String> {
    @Query("""
            select p from Product p
            left join p.category c
            where lower(p.name) like lower(concat('%',:search,'%'))
            or lower(c.name) like lower(concat('%',:search,'%'))
            or lower(p.description) like lower(concat('%',:search,'%'))
            or c.id like :search
            """)
    Page<Product> search(@Param("search") String search, Pageable pageable);
}
