package com.sistema.taxis.controller;

import com.sistema.taxis.model.Viaje;
import com.sistema.taxis.repository.ViajeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class RecorridosController {

    private final ViajeRepository viajeRepository;

    public RecorridosController(ViajeRepository viajeRepository) {
        this.viajeRepository = viajeRepository;
    }

    @GetMapping("/recorridos")
    public String mostrarRecorridos(Model model) {
        List<Viaje> viajes = viajeRepository.findAll();
        model.addAttribute("listaViajes", viajes);
        return "recorridos"; // archivo recorridos.html
    }

    @GetMapping("/recorridos-viajes")
    public String mostrarRecorridosViajes(Model model) {
        List<Viaje> viajes = viajeRepository.findAll();
        model.addAttribute("listaViajes", viajes);
        return "recorridos_viajes"; // archivo recorridos_viajes.html
    }
}
