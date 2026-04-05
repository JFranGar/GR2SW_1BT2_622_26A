package com.example.mobilestore.service;

import com.example.mobilestore.model.Product;
import com.example.mobilestore.repository.interfaces.IProductRepository;
import com.example.mobilestore.service.interfaces.IProductService;

import java.math.BigDecimal;
import java.util.List;

public class ProductService implements IProductService {

    private final IProductRepository productRepository;

    public ProductService(IProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> getFilteredProducts(String brand, String type,
                                             BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.findByFilters(brand, type, minPrice, maxPrice);
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    @Override
    public List<String> getAllBrands() {
        return productRepository.findAllBrands();
    }

    @Override
    public List<String> getAllTypes() {
        return productRepository.findAllTypes();
    }
}