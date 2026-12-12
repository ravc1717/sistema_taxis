package com.sistema.taxis.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InvestigacionController {

    @GetMapping("/investigacion")
    public String investigacion() {
        return "investigacion";
    }

}