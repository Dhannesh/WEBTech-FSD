package com.example.cookie_demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/cookie-login")
public class CookieLoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("CookieLoginServlet doPost");
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if(username.equals("admin") && password.equals("admin")) {
            Cookie cookie = new Cookie("username", username);
            cookie.setMaxAge(10*60); // after 10 minutes
            resp.addCookie(cookie);
            resp.sendRedirect("cookie-dashboard");
        }
        else {
            resp.getWriter().println("Invalid username or password");
        }

    }
}
