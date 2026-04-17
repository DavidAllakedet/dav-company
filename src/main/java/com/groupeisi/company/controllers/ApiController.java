package com.groupeisi.company.controllers;

import com.groupeisi.company.services.IProductService;
import com.groupeisi.company.services.IPurchasesService;
import com.groupeisi.company.services.ISalesService;
import com.groupeisi.company.services.impl.ProductServiceImpl;
import com.groupeisi.company.services.impl.PurchasesServiceImpl;
import com.groupeisi.company.services.impl.SalesServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "apiController", value = "/api/*")
public class ApiController extends HttpServlet {
    private IProductService productService = new ProductServiceImpl();
    private IPurchasesService purchasesService = new PurchasesServiceImpl();
    private ISalesService salesService = new SalesServiceImpl();
    private static Logger logger = LoggerFactory.getLogger(ApiController.class);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        resp.setContentType("text/plain");
        resp.setCharacterEncoding("UTF-8");
        PrintWriter out = resp.getWriter();

        try {
            if ("/products/count".equals(pathInfo)) {
                int count = productService.all() != null ? productService.all().size() : 0;
                out.print(count);
                logger.info("Products count requested: {}", count);

            } else if ("/purchases/count".equals(pathInfo)) {
                int count = purchasesService.all() != null ? purchasesService.all().size() : 0;
                out.print(count);
                logger.info("Purchases count requested: {}", count);

            } else if ("/sales/count".equals(pathInfo)) {
                int count = salesService.all() != null ? salesService.all().size() : 0;
                out.print(count);
                logger.info("Sales count requested: {}", count);

            } else {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                out.print("Endpoint not found");
            }
        } catch (Exception e) {
            logger.error("API error", e);
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("Error");
        }
    }
}