package com.example.cookie_demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/cookie-dashboard")
public class CookieDashboardServlet  extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        Cookie[]cookies = req.getCookies();
        String username = null;

        if(cookies!=null){
            for(Cookie cookie : cookies){
                if("username".equals(cookie.getName())){
                    username = cookie.getValue();
                    break;
                }

            }
            if(username!=null){
                resp.getWriter().println("<h1> Welcome,"+username+"</h1>");
                resp.getWriter().println("<a href='cookie-logout'> Logout</a>");
            }else{
                resp.getWriter().println("<h1> You have logged out, Login first</h1>");
            }
        }else{
            resp.getWriter().println("<h1> Please Login first</h1>");
        }

    }
}
