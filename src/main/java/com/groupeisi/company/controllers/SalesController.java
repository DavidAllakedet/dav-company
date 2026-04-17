package com.groupeisi.company.controllers;

import com.groupeisi.company.config.HibernateUtil;
import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.dto.SalesDto;
import com.groupeisi.company.services.IProductService;
import com.groupeisi.company.services.ISalesService;
import com.groupeisi.company.services.impl.ProductServiceImpl;
import com.groupeisi.company.services.impl.SalesServiceImpl;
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

@WebServlet(name = "sales", value = "/sales")
public class SalesController extends HttpServlet {
    private ISalesService salesService = new SalesServiceImpl();
    private IProductService productService = new ProductServiceImpl();
    private static Logger logger = LoggerFactory.getLogger(SalesController.class);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        
        if ("add".equals(action)) {
            // Get all products for the dropdown
            List<ProductDto> products = productService.all();
            req.setAttribute("products", products);
            req.getRequestDispatcher("/WEB-INF/jsp/addSale.jsp").forward(req, resp);
        } else {
            // List all sales
            req.setAttribute("sales", salesService.all());
            req.getRequestDispatcher("/WEB-INF/jsp/sales.jsp").forward(req, resp);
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

            SalesDto salesDto = new SalesDto();
            salesDto.setProductRef(productRef);
            salesDto.setQuantity(quantity);
            salesDto.setDateP(dateP);

            SalesDto result = salesService.create(salesDto);
            if (result != null) {
                logger.info("Sale created for product: {}", productRef);
                resp.sendRedirect(req.getContextPath() + "/sales");
            } else {
                req.setAttribute("error", "Failed to create sale - check stock");
                List<ProductDto> products = productService.all();
                req.setAttribute("products", products);
                req.getRequestDispatcher("/WEB-INF/jsp/addSale.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            logger.error("Error creating sale: ", e);
            resp.sendRedirect(req.getContextPath() + "/sales");
        }
    }
}