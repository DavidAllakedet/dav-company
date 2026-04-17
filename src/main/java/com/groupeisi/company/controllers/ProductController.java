package com.groupeisi.company.controllers;

import com.groupeisi.company.config.HibernateUtil;
import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.services.IProductService;
import com.groupeisi.company.services.impl.ProductServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "products", value = "/products")
public class ProductController extends HttpServlet {
    private IProductService productService = new ProductServiceImpl();
    private static Logger logger = LoggerFactory.getLogger(ProductController.class);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        
        if ("add".equals(action)) {
            req.getRequestDispatcher("/WEB-INF/jsp/addProduct.jsp").forward(req, resp);
        } else {
            // List all products
            req.setAttribute("products", productService.all());
            req.getRequestDispatcher("/WEB-INF/jsp/products.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String ref = req.getParameter("ref");
        String name = req.getParameter("name");
        String stockStr = req.getParameter("stock");

        try {
            double stock = stockStr != null ? Double.parseDouble(stockStr) : 0;
            ProductDto productDto = new ProductDto(ref, name, stock);

            String action = req.getParameter("action");
            if ("create".equals(action)) {
                ProductDto result = productService.create(productDto);
                if (result != null) {
                    logger.info("Product created: {}", ref);
                    resp.sendRedirect(req.getContextPath() + "/products");
                } else {
                    req.setAttribute("error", "Failed to create product");
                    req.getRequestDispatcher("/WEB-INF/jsp/addProduct.jsp").forward(req, resp);
                }
            } else if ("update".equals(action)) {
                ProductDto result = productService.update(productDto);
                if (result != null) {
                    logger.info("Product updated: {}", ref);
                    resp.sendRedirect(req.getContextPath() + "/products");
                }
            }
        } catch (Exception e) {
            logger.error("Error processing product: ", e);
            resp.sendRedirect(req.getContextPath() + "/products");
        }
    }
}