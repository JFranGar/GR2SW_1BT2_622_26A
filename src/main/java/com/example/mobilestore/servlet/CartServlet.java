package com.example.mobilestore.servlet;

import com.example.mobilestore.model.CartItem;
import com.example.mobilestore.model.User;
import com.example.mobilestore.repository.OrderRepository;
import com.example.mobilestore.repository.ProductRepository;
import com.example.mobilestore.service.CartService;
import com.example.mobilestore.service.ProductService;
import com.example.mobilestore.service.interfaces.ICartService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private ICartService cartService;

    @Override
    public void init() {
        cartService = new CartService(
                new ProductService(new ProductRepository()),
                new OrderRepository()
        );
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null) cart = new ArrayList<>();

        User user = (User) session.getAttribute("user");
        String city = (user != null) ? user.getCity() : "Quito";

        BigDecimal subtotal = cartService.getSubtotal(cart);
        BigDecimal iva = cartService.getIva(subtotal);
        BigDecimal shipping = cartService.getShippingCost(city);
        BigDecimal grandTotal = cartService.getGrandTotal(subtotal, iva, shipping);

        req.setAttribute("cart", cart);
        req.setAttribute("subtotal", subtotal);
        req.setAttribute("iva", iva);
        req.setAttribute("shipping", shipping);
        req.setAttribute("grandTotal", grandTotal);
        req.getRequestDispatcher("/WEB-INF/views/cart.jsp").forward(req, resp);
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        if (session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }

        String action = req.getParameter("action");
        Long productId = Long.parseLong(req.getParameter("productId"));

        switch (action) {
            case "add" -> {
                int qty = Integer.parseInt(req.getParameter("quantity"));
                cartService.addItem(cart, productId, qty);
            }
            case "remove" -> cartService.removeItem(cart, productId);
            case "update" -> {
                int qty = Integer.parseInt(req.getParameter("quantity"));
                cartService.updateQuantity(cart, productId, qty);
            }
        }
        resp.sendRedirect(req.getContextPath() + "/cart");
    }
}
