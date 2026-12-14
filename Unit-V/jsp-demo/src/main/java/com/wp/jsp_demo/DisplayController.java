package com.wp.jsp_demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DisplayController {
    @PostMapping("/display")
    public String displayStudent(@RequestParam("studentName") String name, @RequestParam("rollNumber") String roll, Model model){
        model.addAttribute("studentName", name);
        model.addAttribute("rollNumber", roll);

        return "display";
    }

}
