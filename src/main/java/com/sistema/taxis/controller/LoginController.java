package com.sistema.taxis.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class LoginController {


    @GetMapping("/")
    public String login() {
        return "login";
    }


    @GetMapping("/inicio")
    public String inicio() {
        return "index";
    }
}