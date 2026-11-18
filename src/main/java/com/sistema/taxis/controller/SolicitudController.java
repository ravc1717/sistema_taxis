package com.sistema.taxis.controller;

import com.sistema.taxis.model.Viaje;
import com.sistema.taxis.repository.ViajeRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/solicitud")
public class SolicitudController {

    private final ViajeRepository viajeRepository;

    public SolicitudController(ViajeRepository viajeRepository) {
        this.viajeRepository = viajeRepository;
    }

    // Formulario original
    @GetMapping("/formulario")
    public String mostrarFormulario(Model model) {

        model.addAttribute("viaje", new Viaje());

        return "solicitar";
    }

    // Nuevo formulario de prueba
    @GetMapping("/v2")
    public String mostrarFormularioV2(Model model) {

        model.addAttribute("viaje", new Viaje());

        return "solicitar_v2";
    }

    // Guardar viaje
    @PostMapping("/guardar")
    public String procesarFormulario(Viaje viaje, Model model) {

        System.out.println("================================");
        System.out.println("NUEVA SOLICITUD DE TAXI");
        System.out.println("Cliente: " + viaje.getCliente());
        System.out.println("Origen: " + viaje.getOrigen());
        System.out.println("Destino: " + viaje.getDestino());
        System.out.println("Conductor: " + viaje.getConductor());
        System.out.println("Forma de Pago: " + viaje.getFormaPago());
        System.out.println("Precio: " + viaje.getPrecio());
        System.out.println("================================");

        viajeRepository.save(viaje);

        model.addAttribute(
                "mensaje",
                "Solicitud registrada correctamente");

        return "confirmacion";
    }
}