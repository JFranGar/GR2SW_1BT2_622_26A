package com.example.mobilestore.repository;

import com.example.mobilestore.config.DatabaseConfig;
import com.example.mobilestore.model.User;
import com.example.mobilestore.repository.interfaces.IUserRepository;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Optional;

public class UserRepository implements IUserRepository {

    @Override
    public void save(User user) {
        Transaction tx = null;
        try (Session session = DatabaseConfig.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(user);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    @Override
    public Optional<User> findByUsername(String username) {
        try (Session session = DatabaseConfig.getSessionFactory().openSession()) {
            return session.createQuery(
                            "FROM User u WHERE u.username = :username", User.class)
                    .setParameter("username", username)
                    .uniqueResultOptional();
        }
    }

    @Override
    public Optional<User> findByEmail(String email) {
        try (Session session = DatabaseConfig.getSessionFactory().openSession()) {
            return session.createQuery(
                            "FROM User u WHERE u.email = :email", User.class)
                    .setParameter("email", email)
                    .uniqueResultOptional();
        }
    }

    @Override
    public boolean existsByUsername(String username) {
        return findByUsername(username).isPresent();
    }

    @Override
    public boolean existsByEmail(String email) {
        return findByEmail(email).isPresent();
    }
}
