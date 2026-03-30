package com.group1.shop_runner.service;

import com.group1.shop_runner.entity.Brand;
import com.group1.shop_runner.repository.BrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BrandService {

    @Autowired
    private BrandRepository brandRepository;

    // CREATE
    public Brand createBrand(Brand brand) {
        validateBrand(brand);
        if (brandRepository.existsByName(brand.getName())) {
            throw new IllegalArgumentException("Brand name already exists: " + brand.getName());
        }
        return brandRepository.save(brand);
    }

    // READ - find all
    public List<Brand> getAllBrands() {
        return brandRepository.findAll();
    }

    // READ - find by id
    public Brand getBrandById(Long id) {
        return brandRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Brand not found with id: " + id));
    }

    // UPDATE
    public Brand updateBrand(Long id, Brand brandDetails) {
        validateBrand(brandDetails);
        Brand brand = getBrandById(id);

        // Check if new name conflicts with another brand
        if (!brand.getName().equals(brandDetails.getName()) &&
                brandRepository.existsByName(brandDetails.getName())) {
            throw new IllegalArgumentException("Brand name already exists: " + brandDetails.getName());
        }

        brand.setName(brandDetails.getName());
        return brandRepository.save(brand);
    }

    // DELETE
    public void deleteBrand(Long id) {
        Brand brand = getBrandById(id);
        brandRepository.delete(brand);
    }

    // VALIDATION
    private void validateBrand(Brand brand) {
        if (brand.getName() == null || brand.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Brand name cannot be empty");
        }
        if (brand.getName().length() > 50) {
            throw new IllegalArgumentException("Brand name must not exceed 50 characters");
        }
    }
}
