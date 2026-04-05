package com.example.mobilestore.servlet;

import com.example.mobilestore.repository.UserRepository;
import com.example.mobilestore.service.UserService;
import com.example.mobilestore.service.interfaces.IUserService;
import com.example.mobilestore.util.ShippingCalculator;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private IUserService userService;

    @Override
    public void init() {
        userService = new UserService(new UserRepository());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("cities", ShippingCalculator.getCities().keySet());
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String fullName = req.getParameter("fullName");
        String address = req.getParameter("address");
        String city = req.getParameter("city");

        boolean success = userService.register(username, email, password, fullName, address, city);
        if (success) {
            resp.sendRedirect(req.getContextPath() + "/login?registered=true");
        } else {
            req.setAttribute("error", "El usuario o email ya existe");
            req.setAttribute("cities", ShippingCalculator.getCities().keySet());
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
        }
    }
}
