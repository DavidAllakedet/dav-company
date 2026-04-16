package com.groupeisi.company.controllers;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "welcome", value = "/welcome")
public class WelcomeController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // 🔐 Sécurité : vérifier session utilisateur
        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("account") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // (optionnel) encodage réponse
        resp.setContentType("text/html;charset=UTF-8");

        // 👉 forward vers JSP protégée
        req.getRequestDispatcher("/WEB-INF/jsp/welcome.jsp")
                .forward(req, resp);
    }
}