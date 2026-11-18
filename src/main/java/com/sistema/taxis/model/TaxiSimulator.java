package com.sistema.taxis.model;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TaxiSimulator {

    private final SimpMessagingTemplate messagingTemplate;

    public TaxiSimulator(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @Scheduled(fixedRate = 5000)
    public void moverTaxi() {
        Ubicacion ubicacion = new Ubicacion(
            13.6929 + Math.random()/100,
            -89.2182 + Math.random()/100
        );
        messagingTemplate.convertAndSend("/topic/taxi", ubicacion);
    }
}
