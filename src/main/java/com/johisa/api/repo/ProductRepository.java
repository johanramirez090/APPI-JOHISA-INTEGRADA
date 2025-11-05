package com.johisa.api.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.johisa.api.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySku(String sku);
    boolean existsBySku(String sku);
}
