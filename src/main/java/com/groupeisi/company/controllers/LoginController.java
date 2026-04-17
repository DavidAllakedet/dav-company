package com.groupeisi.company.controllers;

import com.groupeisi.company.config.HibernateUtil;
import com.groupeisi.company.dto.AccountDto;
import com.groupeisi.company.services.IAccountService;
import com.groupeisi.company.services.impl.AccountServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name="login", value = "/login")
public class LoginController extends HttpServlet {

    private IAccountService accountService;
private static Logger logger = LoggerFactory.getLogger(LoginController.class);
    @Override
    public void init(ServletConfig config) throws ServletException {
        accountService = new AccountServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getParameter("auth") != null){
            if (req.getParameter("auth").equals("no")){
                req.setAttribute("message", "Email ou mot de passe incorect.");
            }
        }
        req.getRequestDispatcher("index.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        logger.info("Login attempt: username={}, password length={}", username, password != null ? password.length() : 0);

        try {
            AccountDto accountDto = accountService.login(username, password);
            if (accountDto != null) {
                req.getSession(true).setAttribute("account", accountDto);
                resp.sendRedirect(req.getContextPath() + "/welcome");
            } else {
                resp.sendRedirect(req.getContextPath() + "/login?auth=no");
            }
        } catch (Exception e) {
            logger.error("Login error", e);
            resp.sendRedirect(req.getContextPath() + "/login?auth=no");
        }
    }
}
