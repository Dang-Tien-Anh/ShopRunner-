package com.group1.shop_runner.service;

import com.group1.shop_runner.entity.ProductImage;
import com.group1.shop_runner.repository.ProductImageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductImageService {

    @Autowired
    private ProductImageRepository productImageRepository;

    // CREATE
    public ProductImage createProductImage(ProductImage productImage) {
        validateProductImage(productImage);
        if (productImageRepository.existsByProductIdAndPosition(
                productImage.getProduct().getId(), productImage.getPosition())) {
            throw new IllegalArgumentException("Image position already exists for this product");
        }
        productImage.setCreatedAt(LocalDateTime.now());
        productImage.setUpdatedAt(LocalDateTime.now());
        return productImageRepository.save(productImage);
    }

    // READ - all images for a product
    public List<ProductImage> getImagesByProduct(Long productId) {
        return productImageRepository.findByProductId(productId);
    }

    // READ - single image
    public ProductImage getImageById(Long id) {
        return productImageRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ProductImage not found with id: " + id));
    }

    // UPDATE
    public ProductImage updateProductImage(Long id, ProductImage details) {
        validateProductImage(details);
        ProductImage image = getImageById(id);

        if (!image.getPosition().equals(details.getPosition()) &&
                productImageRepository.existsByProductIdAndPosition(
                        details.getProduct().getId(), details.getPosition())) {
            throw new IllegalArgumentException("Image position already exists for this product");
        }

        image.setImageUrl(details.getImageUrl());
        image.setPosition(details.getPosition());
        image.setUpdatedAt(LocalDateTime.now());
        return productImageRepository.save(image);
    }

    // DELETE
    public void deleteProductImage(Long id) {
        ProductImage image = getImageById(id);
        productImageRepository.delete(image);
    }

    // VALIDATION
    private void validateProductImage(ProductImage productImage) {
        if (productImage.getImageUrl() == null || productImage.getImageUrl().trim().isEmpty()) {
            throw new IllegalArgumentException("Image URL cannot be empty");
        }
        if (productImage.getImageUrl().length() > 500) {
            throw new IllegalArgumentException("Image URL must not exceed 500 characters");
        }
        if (productImage.getPosition() == null || productImage.getPosition() < 0) {
            throw new IllegalArgumentException("Position must be a non-negative integer");
        }
    }
}