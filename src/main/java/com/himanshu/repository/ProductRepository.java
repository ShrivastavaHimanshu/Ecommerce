package com.himanshu.repository;

import com.himanshu.entity.Product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {



    Optional<Product> findByName(String name);

    Page<Product> findByPriceGreaterThan(BigDecimal price, Pageable pageable);

    @Query(value = "SELECT * FROM products", nativeQuery = true)
    List<Product> findAllNative();
}
