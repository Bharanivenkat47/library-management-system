package com.example.library.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "index";
    }


@GetMapping("/history")
public String historyPage(){
    return "history";
}

@GetMapping("/admin")
public String admin(){
    return "admin";
}

}

