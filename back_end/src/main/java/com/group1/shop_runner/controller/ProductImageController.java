package com.group1.shop_runner.controller;

import com.group1.shop_runner.entity.ProductImage;
import com.group1.shop_runner.service.ProductImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product-images")
public class ProductImageController {

    @Autowired
    private ProductImageService productImageService;

    @PostMapping
    public ResponseEntity<ProductImage> createImage(@RequestBody ProductImage productImage) {
        ProductImage created = productImageService.createProductImage(productImage);
        return ResponseEntity.ok(created);
    }

    @GetMapping
    public ResponseEntity<List<ProductImage>> getImagesByProduct(@RequestParam Long productId) {
        List<ProductImage> images = productImageService.getImagesByProduct(productId);
        return ResponseEntity.ok(images);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductImage> getImageById(@PathVariable Long id) {
        ProductImage image = productImageService.getImageById(id);
        return ResponseEntity.ok(image);
    }
}