package com.sistema.taxis.controller;

import com.sistema.taxis.model.Ubicacion;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class TaxiController {

    private final SimpMessagingTemplate messagingTemplate;

    public TaxiController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    // Cambiamos el endpoint a "/taxi" para evitar conflicto con GpsController
    @MessageMapping("/taxi")
    public void enviarUbicacionTaxi(Ubicacion ubicacion) {
        messagingTemplate.convertAndSend("/topic/taxi", ubicacion);
    }
}
