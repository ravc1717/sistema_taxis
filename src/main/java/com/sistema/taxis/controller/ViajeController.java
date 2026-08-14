package com.sistema.taxis.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sistema.taxis.model.Viaje;
import com.sistema.taxis.service.ViajeService;

@Controller
public class ViajeController {

    private final ViajeService service;

    public ViajeController(ViajeService service) {
        this.service = service;
    }

    // ==================================
    // PANEL ADMINISTRADOR
    // ==================================

    @GetMapping("/")
    public String index(Model model) {

        model.addAttribute(
                "viajes",
                service.listar()
        );

        model.addAttribute(
                "viaje",
                new Viaje()
        );

        return "index";
    }

    // ==================================
    // PAGINA CLIENTE
    // ==================================

    @GetMapping("/solicitar")
    public String solicitar(Model model) {

        model.addAttribute(
                "viaje",
                new Viaje()
        );

        return "solicitar";
    }

    // ==================================
    // NUEVA PAGINA DE RECORRIDOS
    // ==================================

    @GetMapping("/recorridos")
    public String recorridos(Model model) {

        model.addAttribute(
                "viajes",
                service.listar()
        );

        return "recorridos";
    }

    // ==================================
    // GUARDAR DESDE INDEX
    // ==================================

    @PostMapping("/viaje/guardar")
    public String guardar(
            @ModelAttribute Viaje viaje
    ) {

        if (viaje.getEstado() == null ||
            viaje.getEstado().isBlank()) {

            viaje.setEstado("PENDIENTE");
        }

        service.guardar(viaje);

        return "redirect:/";
    }

    // ==================================
    // GUARDAR DESDE SOLICITAR
    // ==================================

    @PostMapping("/solicitar")
    public String guardarSolicitud(
            @ModelAttribute Viaje viaje
    ) {

        viaje.setEstado("PENDIENTE");

        service.guardar(viaje);

        // La carrera aparece directamente
        // en el panel principal

        return "redirect:/";
    }

    // ==================================
    // CAMBIAR ESTADO
    // ==================================

    @PostMapping("/estado/{id}")
    public String cambiarEstado(
            @PathVariable Long id,
            @RequestParam String estado
    ) {

        service.cambiarEstado(
                id,
                estado
        );

        return "redirect:/";
    }

    // ==================================
    // ELIMINAR VIAJE
    // ==================================

    @GetMapping("/viaje/eliminar/{id}")
    public String eliminar(
            @PathVariable Long id
    ) {

        service.eliminar(id);

        return "redirect:/";
    }

}