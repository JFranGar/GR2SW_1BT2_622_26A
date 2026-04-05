package com.example.mobilestore.repository;

import com.example.mobilestore.config.DatabaseConfig;
import com.example.mobilestore.model.Order;
import com.example.mobilestore.repository.interfaces.IOrderRepository;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class OrderRepository implements IOrderRepository {

    @Override
    public Order save(Order order) {
        Transaction tx = null;
        try (Session session = DatabaseConfig.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(order);
            tx.commit();
            return order;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}