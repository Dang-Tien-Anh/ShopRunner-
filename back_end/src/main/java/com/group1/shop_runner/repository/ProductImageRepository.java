package com.group1.shop_runner.repository;

import com.group1.shop_runner.entity.ProductImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductImageRepository extends JpaRepository<ProductImage, Long> {
    List<ProductImage> findByProductId(Long productId);
    boolean existsByProductIdAndPosition(Long productId, Integer position);
}