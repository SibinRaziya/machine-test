package com.sibinix.dev.ecom.module_purchase.repository;

import com.sibinix.dev.ecom.module_purchase.entity.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseRepository extends JpaRepository<Purchase,Long> {
}
