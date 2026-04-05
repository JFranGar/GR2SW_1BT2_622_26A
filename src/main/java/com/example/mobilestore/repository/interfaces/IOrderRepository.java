package com.example.mobilestore.repository.interfaces;

import com.example.mobilestore.model.Order;

public interface IOrderRepository {
    Order save(Order order);
}