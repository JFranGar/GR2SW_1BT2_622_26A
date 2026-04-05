package com.example.mobilestore.service.interfaces;

import com.example.mobilestore.model.Product;

import java.math.BigDecimal;
import java.util.List;

public interface IProductService {
    List<Product> getAllProducts();
    List<Product> getFilteredProducts(String brand, String type, BigDecimal minPrice, BigDecimal maxPrice);
    Product getProductById(Long id);
    List<String> getAllBrands();
    List<String> getAllTypes();
}
