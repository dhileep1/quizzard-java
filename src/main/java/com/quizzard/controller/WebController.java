package com.quizzard.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/")
    public String mainPage() {
        return "forward:/main.html";
    }

    @GetMapping("/join")
    public String joinPage() {
        return "forward:/join.html";
    }

    @GetMapping("/create")
    public String createPage() {
        return "forward:/create.html";
    }

    @GetMapping("/quiz")
    public String quizPage() {
        return "forward:/index.html";
    }
}
