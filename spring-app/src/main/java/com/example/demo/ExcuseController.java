package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ExcuseController {

    private final ExcuseService excuseService;

    public ExcuseController(ExcuseService excuseService) {
        this.excuseService = excuseService;
    }

    @GetMapping("/excuse")
    public String excuse(Model model) {
        Excuse randomExcuse = excuseService.getRandomExcuse();
        model.addAttribute("excuse", randomExcuse != null ? randomExcuse.getText() : "No excuses available");
        return "home/excuse";
    }
}
