package com.example.mobilestore.servlet;

import com.example.mobilestore.model.Product;
import com.example.mobilestore.repository.ProductRepository;
import com.example.mobilestore.service.ProductService;
import com.example.mobilestore.service.interfaces.IProductService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private IProductService productService;

    @Override
    public void init() {
        productService = new ProductService(new ProductRepository());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String brand = req.getParameter("brand");
        String type = req.getParameter("type");
        String minPriceStr = req.getParameter("minPrice");
        String maxPriceStr = req.getParameter("maxPrice");

        BigDecimal minPrice = (minPriceStr != null && !minPriceStr.isEmpty())
                ? new BigDecimal(minPriceStr) : null;
        BigDecimal maxPrice = (maxPriceStr != null && !maxPriceStr.isEmpty())
                ? new BigDecimal(maxPriceStr) : null;

        List<Product> products;
        if ((brand == null || brand.isEmpty()) && (type == null || type.isEmpty())
                && minPrice == null && maxPrice == null) {
            products = productService.getAllProducts();
        } else {
            products = productService.getFilteredProducts(brand, type, minPrice, maxPrice);
        }

        req.setAttribute("products", products);
        req.setAttribute("brands", productService.getAllBrands());
        req.setAttribute("types", productService.getAllTypes());
        req.setAttribute("selectedBrand", brand);
        req.setAttribute("selectedType", type);
        req.setAttribute("minPrice", minPriceStr);
        req.setAttribute("maxPrice", maxPriceStr);

        req.getRequestDispatcher("/WEB-INF/views/products.jsp").forward(req, resp);
    }
}