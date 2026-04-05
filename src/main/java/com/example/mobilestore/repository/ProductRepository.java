package com.example.mobilestore.repository;

import com.example.mobilestore.config.DatabaseConfig;
import com.example.mobilestore.model.Product;
import com.example.mobilestore.repository.interfaces.IProductRepository;
import org.hibernate.Session;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductRepository implements IProductRepository {

    @Override
    public List<Product> findAll() {
        try (Session session = DatabaseConfig.getSessionFactory().openSession()) {
            return session.createQuery("FROM Product", Product.class).list();
        }
    }

    @Override
    public Optional<Product> findById(Long id) {
        try (Session session = DatabaseConfig.getSessionFactory().openSession()) {
            return Optional.ofNullable(session.get(Product.class, id));
        }
    }

    @Override
    public List<Product> findByFilters(String brand, String type, BigDecimal minPrice, BigDecimal maxPrice) {
        try (Session session = DatabaseConfig.getSessionFactory().openSession()) {
            StringBuilder hql = new StringBuilder("FROM Product p WHERE 1=1");
            if (brand != null && !brand.isEmpty()) hql.append(" AND p.brand = :brand");
            if (type != null && !type.isEmpty()) hql.append(" AND p.type = :type");
            if (minPrice != null) hql.append(" AND p.price >= :minPrice");
            if (maxPrice != null) hql.append(" AND p.price <= :maxPrice");

            var query = session.createQuery(hql.toString(), Product.class);
            if (brand != null && !brand.isEmpty()) query.setParameter("brand", brand);
            if (type != null && !type.isEmpty()) query.setParameter("type", type);
            if (minPrice != null) query.setParameter("minPrice", minPrice);
            if (maxPrice != null) query.setParameter("maxPrice", maxPrice);

            return query.list();
        }
    }

    @Override
    public List<String> findAllBrands() {
        try (Session session = DatabaseConfig.getSessionFactory().openSession()) {
            return session.createQuery("SELECT DISTINCT p.brand FROM Product p ORDER BY p.brand", String.class).list();
        }
    }

    @Override
    public List<String> findAllTypes() {
        try (Session session = DatabaseConfig.getSessionFactory().openSession()) {
            return session.createQuery("SELECT DISTINCT p.type FROM Product p ORDER BY p.type", String.class).list();
        }
    }
}