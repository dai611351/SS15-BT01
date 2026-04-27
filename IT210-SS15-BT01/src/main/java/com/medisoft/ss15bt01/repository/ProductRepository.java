package com.medisoft.ss15bt01.repository;


import com.medisoft.ss15bt01.enity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
            String category, Double maxPrice, Integer stockQuantityThreshold);
}