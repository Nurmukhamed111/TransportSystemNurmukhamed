package com.example.TransportManagementSystemNurmukhamed.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "redirect:/register.html";
    }

    @GetMapping("/admin-panel")
    public String adminPanel() {
        return "admin";
    }
}

