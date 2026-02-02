package com.scaler.productservicenov24.repositories;

import com.scaler.productservicenov24.models.Product;
import com.scaler.productservicenov24.repositories.projections.ProductWithTitleAndPrice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Override
    Optional<Product> findById(Long productId);

    @Override
    Page<Product> findAll(Pageable pageable);
    //this query should be paginated

    Product save(Product product);

    @Query("SELECT p.title AS title, p.price AS price FROM products p WHERE p.id = :id")
    ProductWithTitleAndPrice getTitleAndPriceById(@Param("id") Long id);


}
