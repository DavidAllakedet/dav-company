package com.groupeisi.company.controllers;

import com.groupeisi.company.config.HibernateUtil;
import com.groupeisi.company.dto.PurchasesDto;
import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.services.IPurchasesService;
import com.groupeisi.company.services.IProductService;
import com.groupeisi.company.services.impl.PurchasesServiceImpl;
import com.groupeisi.company.services.impl.ProductServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet(name = "purchases", value = "/purchases")
public class PurchasesController extends HttpServlet {
    private IPurchasesService purchasesService = new PurchasesServiceImpl();
    private IProductService productService = new ProductServiceImpl();
    private static Logger logger = LoggerFactory.getLogger(PurchasesController.class);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        
        if ("add".equals(action)) {
            // Get all products for the dropdown
            List<ProductDto> products = productService.all();
            req.setAttribute("products", products);
            req.getRequestDispatcher("/WEB-INF/jsp/addPurchase.jsp").forward(req, resp);
        } else {
            // List all purchases
            req.setAttribute("purchases", purchasesService.all());
            req.getRequestDispatcher("/WEB-INF/jsp/purchases.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String productRef = req.getParameter("productRef");
        String quantityStr = req.getParameter("quantity");
        String dateStr = req.getParameter("dateP");

        try {
            double quantity = Double.parseDouble(quantityStr);
            Date dateP = dateStr != null && !dateStr.isEmpty() 
                ? new SimpleDateFormat("yyyy-MM-dd").parse(dateStr) 
                : new Date();

            PurchasesDto purchasesDto = new PurchasesDto();
            purchasesDto.setProductRef(productRef);
            purchasesDto.setQuantity(quantity);
            purchasesDto.setDateP(dateP);

            PurchasesDto result = purchasesService.create(purchasesDto);
            if (result != null) {
                logger.info("Purchase created for product: {}", productRef);
                resp.sendRedirect(req.getContextPath() + "/purchases");
            } else {
                req.setAttribute("error", "Failed to create purchase");
                List<ProductDto> products = productService.all();
                req.setAttribute("products", products);
                req.getRequestDispatcher("/WEB-INF/jsp/addPurchase.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            logger.error("Error creating purchase: ", e);
            resp.sendRedirect(req.getContextPath() + "/purchases");
        }
    }
}