package com.sistema.taxis.controller;

import com.sistema.taxis.service.ProcesoAutomaticoService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {


    private final ProcesoAutomaticoService proceso;


    public AdminController(ProcesoAutomaticoService proceso) {

        this.proceso = proceso;

    }


    @GetMapping("/admin/cierre")
    public String ejecutarCierreManual() {


        System.out.println("ENTRANDO AL CIERRE");


        proceso.ejecutarAhora();


        return "redirect:/";

    }

}