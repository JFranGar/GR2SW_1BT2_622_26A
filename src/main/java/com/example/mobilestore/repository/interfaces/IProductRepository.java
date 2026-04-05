package com.example.mobilestore.repository.interfaces;

import com.example.mobilestore.model.Product;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface IProductRepository {
    List<Product> findAll();
    Optional<Product> findById(Long id);
    List<Product> findByFilters(String brand, String type, BigDecimal minPrice, BigDecimal maxPrice);
    List<String> findAllBrands();
    List<String> findAllTypes();
}