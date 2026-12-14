package com.wp.jsp_demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WelcomeController {
    @GetMapping("/hello")
    public String hi(){
        return "welcome"; // it will return welcome.jsp
    }
}
