package com.ecommerce.sb_ecom.modules.category;

import com.ecommerce.sb_ecom.common.entity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "categories")
public class Category extends BaseEntity {
    @NotBlank
    @Size(min = 1, max = 20,message = "Category Name must between 1-20 characters long")
    private String name;
}
