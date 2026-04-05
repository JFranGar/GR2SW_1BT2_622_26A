package com.example.mobilestore.service.interfaces;

import com.example.mobilestore.model.CartItem;
import com.example.mobilestore.model.Order;
import com.example.mobilestore.model.User;

import java.math.BigDecimal;
import java.util.List;

public interface ICartService {
    void addItem(List<CartItem> cart, Long productId, int quantity);
    void removeItem(List<CartItem> cart, Long productId);
    void updateQuantity(List<CartItem> cart, Long productId, int quantity);
    BigDecimal getSubtotal(List<CartItem> cart);
    BigDecimal getIva(BigDecimal subtotal);
    BigDecimal getShippingCost(String city);
    BigDecimal getGrandTotal(BigDecimal subtotal, BigDecimal iva, BigDecimal shipping);
    Order checkout(List<CartItem> cart, User user, String city);
}
