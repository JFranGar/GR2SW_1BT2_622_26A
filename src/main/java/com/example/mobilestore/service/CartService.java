package com.example.mobilestore.service;

import com.example.mobilestore.model.*;
import com.example.mobilestore.repository.interfaces.IOrderRepository;
import com.example.mobilestore.service.interfaces.ICartService;
import com.example.mobilestore.service.interfaces.IProductService;
import com.example.mobilestore.util.ShippingCalculator;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class CartService implements ICartService {

    private static final BigDecimal IVA_RATE = new BigDecimal("0.15");

    private final IProductService productService;
    private final IOrderRepository orderRepository;

    public CartService(IProductService productService, IOrderRepository orderRepository) {
        this.productService = productService;
        this.orderRepository = orderRepository;
    }

    @Override
    public void addItem(List<CartItem> cart, Long productId, int quantity) {
        for (CartItem item : cart) {
            if (item.getProduct().getId().equals(productId)) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        Product product = productService.getProductById(productId);
        if (product != null) {
            cart.add(new CartItem(product, quantity));
        }
    }

    @Override
    public void removeItem(List<CartItem> cart, Long productId) {
        cart.removeIf(item -> item.getProduct().getId().equals(productId));
    }

    @Override
    public void updateQuantity(List<CartItem> cart, Long productId, int quantity) {
        if (quantity <= 0) {
            removeItem(cart, productId);
            return;
        }
        for (CartItem item : cart) {
            if (item.getProduct().getId().equals(productId)) {
                item.setQuantity(quantity);
                return;
            }
        }
    }

    @Override
    public BigDecimal getSubtotal(List<CartItem> cart) {
        return cart.stream()
                .map(CartItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal getIva(BigDecimal subtotal) {
        return subtotal.multiply(IVA_RATE).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal getShippingCost(String city) {
        return ShippingCalculator.calculate(city);
    }

    @Override
    public BigDecimal getGrandTotal(BigDecimal subtotal, BigDecimal iva, BigDecimal shipping) {
        return subtotal.add(iva).add(shipping).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public Order checkout(List<CartItem> cart, User user, String city) {
        BigDecimal subtotal = getSubtotal(cart);
        BigDecimal iva = getIva(subtotal);
        BigDecimal shipping = getShippingCost(city);
        BigDecimal grandTotal = getGrandTotal(subtotal, iva, shipping);

        Order order = new Order();
        order.setUser(user);
        order.setTotal(subtotal);
        order.setIva(iva);
        order.setShippingCost(shipping);
        order.setGrandTotal(grandTotal);
        order.setStatus("CONFIRMED");

        List<OrderItem> items = new ArrayList<>();
        for (CartItem cartItem : cart) {
            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setProduct(cartItem.getProduct());
            oi.setQuantity(cartItem.getQuantity());
            oi.setUnitPrice(cartItem.getProduct().getPrice());
            items.add(oi);
        }
        order.setItems(items);

        return orderRepository.save(order);
    }
}