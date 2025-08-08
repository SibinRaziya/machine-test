package com.sibinix.dev.ecom.module_purchase.controller;

import com.sibinix.dev.ecom.module_purchase.entity.Purchase;
import com.sibinix.dev.ecom.module_purchase.repository.PurchaseRepository;
import com.sibinix.dev.ecom.module_user.repository.UserRepsitory;
import com.sibinix.dev.ecom.module_product.repository.ProductRepository;
import com.sibinix.dev.ecom.module_user.entity.User;
import com.sibinix.dev.ecom.module_product.entity.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/purchases")
@RequiredArgsConstructor
public class PurchaseController {
    @Autowired
    private  PurchaseRepository purchaseRepository;
    @Autowired
    private  UserRepsitory userRepsitory;
    @Autowired
    private  ProductRepository productRepository;

    // Create purchase
    @PostMapping
    public ResponseEntity<?> createPurchase(@RequestBody Purchase purchase) {
        Optional<User> user = userRepsitory.findById(purchase.getUser().getId());
       Optional<Product> product = productRepository.findById(purchase.getProduct().getId());

        if (user.isEmpty() || product.isEmpty()) {
            return ResponseEntity.badRequest().body("User or Product not found.");
        }

        purchase.setUser(user.get());
        purchase.setProduct(product.get());

        // Auto-calculate total price
        BigDecimal totalPrice = product.get().getPrice().multiply(BigDecimal.valueOf(purchase.getQuantity()));
        purchase.setTotalPrice(totalPrice);
        purchase.setPurchasedAt(LocalDateTime.now());

        return ResponseEntity.ok(purchaseRepository.save(purchase));
    }

    // Get all purchases
    @GetMapping
    public ResponseEntity<List<Purchase>> getAllPurchases() {
        return ResponseEntity.ok(purchaseRepository.findAll());
    }

    // Get purchase by ID
    @GetMapping("/{id}")
    public ResponseEntity<Purchase> getPurchaseById(@PathVariable Long id) {
        return purchaseRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update purchase
    @PutMapping("/{id}")
    public ResponseEntity<?> updatePurchase(@PathVariable Long id, @RequestBody Purchase updatedPurchase) {
        return purchaseRepository.findById(id)
                .map(existingPurchase -> {
                    Optional<User> user = userRepsitory.findById(updatedPurchase.getUser().getId());
                    Optional<Product> product = productRepository.findById(updatedPurchase.getProduct().getId());

                    if (user.isEmpty() || product.isEmpty()) {
                        return ResponseEntity.badRequest().body("User or Product not found.");
                    }

                    existingPurchase.setUser(user.get());
                    existingPurchase.setProduct(product.get());
                    existingPurchase.setQuantity(updatedPurchase.getQuantity());

                    // Recalculate total price
                   // BigDecimal totalPrice = product.get().getPrice().multiply(BigDecimal.valueOf(updatedPurchase.getQuantity()));
                   // existingPurchase.setTotalPrice(totalPrice);
                    existingPurchase.setPurchasedAt(LocalDateTime.now());

                    return ResponseEntity.ok(purchaseRepository.save(existingPurchase));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete purchase
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePurchase(@PathVariable Long id) {
        if (purchaseRepository.existsById(id)) {
            purchaseRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
