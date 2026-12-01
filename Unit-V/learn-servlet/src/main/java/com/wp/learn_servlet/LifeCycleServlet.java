package com.wp.learn_servlet;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(value = "/life", loadOnStartup = 1)
public class LifeCycleServlet extends HttpServlet {
    @Override
    public void init() {
        System.out.println("Init() - Once");
    }

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        System.out.println("doGet() - every request");
        res.getWriter().println("Life cycle demo");
    }

    @Override
    public void destroy() {
        System.out.println("Destroy() - once");
        
    }
}
