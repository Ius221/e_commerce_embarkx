package com.ecommerce.sb_ecom.modules.user;

import com.ecommerce.sb_ecom.common.entity.BaseEntity;
import com.ecommerce.sb_ecom.modules.address.Address;
import com.ecommerce.sb_ecom.modules.product.Product;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import jakarta.validation.constraints.Email;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Transactional
@Builder
public class User extends BaseEntity {
    private String username;

    @Column(unique = true)
    @Email
    private String email;

    private String password;

    private Long phoneNumber;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    //=======================
    // Relationship Declared
    //=======================
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Address> address;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Product> products;

}
