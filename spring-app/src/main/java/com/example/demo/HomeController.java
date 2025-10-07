package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/") // THIS IS THE ONLY ROOT MAPPING
    public String home() {
        return "home/home"; // Make sure this matches your template path
    }
}
