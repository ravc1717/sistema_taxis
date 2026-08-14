package com.sistema.taxis.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InduccionController {


    @GetMapping("/induccion")
    public String induccion(){

        return "induccion";

    }

}
