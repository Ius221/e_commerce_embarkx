package com.ecommerce.sb_ecom.modules.product;

import com.ecommerce.sb_ecom.common.entity.BaseEntity;
import com.ecommerce.sb_ecom.modules.category.Category;
import com.ecommerce.sb_ecom.modules.user.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import lombok.*;

@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "products")
public class Product extends BaseEntity {
    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(nullable = false)
    private Integer quantity;

    private Integer discount;

    @Column(nullable = false)
    @DecimalMin(value = "5.0", message = "Price must be at least 5")
    private Double price;

    //=======================
    // Relationship Declared
    //=======================

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id")
    @JsonIgnore
    private Category category;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="user_id")
    @JsonIgnore
    private User user;
}