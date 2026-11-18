package com.sistema.taxis.controller;

import com.sistema.taxis.model.Viaje;
import com.sistema.taxis.service.ViajeService;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/viajes")
public class ViajeRestController {

    private final ViajeService service;
    private final SimpMessagingTemplate messagingTemplate;

    public ViajeRestController(ViajeService service, SimpMessagingTemplate messagingTemplate) {
        this.service = service;
        this.messagingTemplate = messagingTemplate;
    }

    // Listar todos los viajes
    @GetMapping
    public List<Viaje> listar() {
        return service.listar();
    }

    // Crear un nuevo viaje
    @PostMapping
    public Viaje crear(@RequestBody Viaje viaje) {
        if (viaje.getEstado() == null || viaje.getEstado().isBlank()) {
            viaje.setEstado("PENDIENTE");
        }
        Viaje guardado = service.guardar(viaje);
        // Notificar al panel en tiempo real
        messagingTemplate.convertAndSend("/topic/viajes", guardado);
        return guardado;
    }

    // Actualizar estado de un viaje (Completar / Cancelar)
    @PutMapping("/{id}")
    public Viaje actualizarEstado(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String nuevoEstado = body.get("estado");
        Viaje viaje = service.buscarPorId(id); // 👈 ahora sí existe
        if (viaje == null) {
            throw new RuntimeException("Viaje no encontrado con id " + id);
        }
        viaje.setEstado(nuevoEstado);
        Viaje actualizado = service.guardar(viaje);
        // Notificar al panel en tiempo real
        messagingTemplate.convertAndSend("/topic/viajes", actualizado);
        return actualizado;
    }
}



