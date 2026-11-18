package com.sistema.taxis.controller;

import com.sistema.taxis.model.Ubicacion;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UbicacionController {

    @PostMapping("/ubicacion")
    public ResponseEntity<String> actualizarUbicacion(@RequestBody Ubicacion ubicacion) {
        System.out.println("Ubicación cliente: " + ubicacion.getLatitud() + ", " + ubicacion.getLongitud());
        // Aquí puedes guardar en BD o enviar por WebSocket
        return ResponseEntity.ok("Ubicación recibida");
    }
}

