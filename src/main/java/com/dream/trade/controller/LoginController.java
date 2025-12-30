package com.dream.trade.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class LoginController {

    @GetMapping("/login")
    public String getMethodName() {
        return "I am from the login endpoint";
    }
    

    
}