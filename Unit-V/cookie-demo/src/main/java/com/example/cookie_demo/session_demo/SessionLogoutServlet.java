package com.example.cookie_demo.session_demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

public class SessionLogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        resp.setContentType("text/html;charset=utf-8");
        resp.getWriter().println("<h2>Session invalidated successfully</h2>");
        resp.getWriter().println("<a href='"+req.getContextPath()+"/'>Login Again</a>");
    }
}
