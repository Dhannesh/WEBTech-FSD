package com.example.cookie_demo.session_demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/session-dashboard")
public class SessionDashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        HttpSession session = req.getSession(false);
        if(session==null || session.getAttribute("username")==null){
            resp.getWriter().println("Session Not Found, Please login again");
            return;
        }
        String username = (String) session.getAttribute("username");
        String role = (String) session.getAttribute("role");
        Integer studId = (Integer)session.getAttribute("studId");
        resp.getWriter().println("<h1>Session Dashboard</h1>"+
                "<p>Role:"+role+"</p>"+
                "<h2>"+username+"</h2>"+
                "<h3>Student Id:"+studId+"</h3>"+
                "<p>SessionId:"+session.getId()+"</p>");

        resp.getWriter().println("<a href='"+req.getContextPath()+"/session-logout'>Logout</a>");

    }
}
