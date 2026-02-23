package com.university.studentManagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/hm")
public class HomeController {

    @GetMapping("/home")
    public String home() {
        return "home";  // This should map to src/main/resources/templates/home.html
    }

}