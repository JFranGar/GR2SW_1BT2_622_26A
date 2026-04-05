package com.example.mobilestore.servlet;

import com.example.mobilestore.model.CartItem;
import com.example.mobilestore.model.Order;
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
import java.util.ArrayList;
import java.util.List;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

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
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/cart");
            return;
        }

        Order order = cartService.checkout(cart, user, user.getCity());
        session.setAttribute("cart", new ArrayList<>());
        session.setAttribute("lastOrder", order);

        resp.sendRedirect(req.getContextPath() + "/checkout?success=true");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(req, resp);
    }
}
