package com.groupeisi.company.config;

import com.groupeisi.company.dto.AccountDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class PrivateFilter implements Filter {

    private static Logger logger = LoggerFactory.getLogger(PrivateFilter.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        
        HttpSession session = req.getSession(false);
        AccountDto account = (session != null) ? (AccountDto) session.getAttribute("account") : null;
        
        String chemin = req.getServletPath();
        String contextPath = req.getContextPath();
        String method = req.getMethod();
        
        logger.debug("Path: {}, Context: {}, Method: {}", chemin, contextPath, method);

        boolean isPublic =
            account != null ||
            chemin.equals("/") ||
            chemin.equals("") ||
            chemin.equals("/login") ||
            chemin.equals("/signup") ||
            chemin.equals("/logout") ||
            chemin.equals("/index.jsp") ||
            chemin.startsWith("/public/") ||
            chemin.startsWith("/api/") ||
            chemin.contains(".css") ||
            chemin.contains(".js") ||
            chemin.contains(".png") ||
            chemin.contains(".jpg") ||
            chemin.contains(".ico") ||
            chemin.contains(".gif") ||
            (chemin.equals("/login") && method.equalsIgnoreCase("POST")) ||
            (chemin.equals("/signup") && method.equalsIgnoreCase("POST"));

        if (isPublic) {
            chain.doFilter(request, response);
        } else {
            logger.debug("Redirecting to login for path: {}", chemin);
            res.sendRedirect(contextPath + "/login");
        }
    }

    @Override
    public void destroy() {
        logger.info("Filter destroyed");
    }

    @Override
    public void init(FilterConfig arg0) throws ServletException {
        logger.info("Filter initialized");
    }
}