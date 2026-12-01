package com.example.cookie_demo.session_demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/session-login")
public class SessionLoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        System.out.println("username: " + username);
        System.out.println("password: " + password);
        if(username.equals("admin") && password.equals("admin")) {
            HttpSession session = req.getSession();
            session.setAttribute("username", username);
            session.setAttribute("role", "STUDENT");
            session.setAttribute("studId",101);
            session.setMaxInactiveInterval(60);
            req.changeSessionId();
//            res.sendRedirect("session-dashboard");
           res.sendRedirect( res.encodeRedirectURL(req.getContextPath()+"/session-dashboard"));
        }
        else{
            res.getWriter().println("Invalid username or password");
        }
    }
}
