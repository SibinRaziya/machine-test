package com.sibinix.dev.ecom.module_product.repository;

import com.sibinix.dev.ecom.module_product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
