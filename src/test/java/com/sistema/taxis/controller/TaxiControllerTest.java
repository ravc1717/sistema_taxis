package com.sistema.taxis.controller;

import static org.mockito.Mockito.verify;

import com.sistema.taxis.model.Ubicacion;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.messaging.simp.SimpMessagingTemplate;

@ExtendWith(MockitoExtension.class)
class TaxiControllerTest {

    @Mock
    private SimpMessagingTemplate messagingTemplate;

    @InjectMocks
    private TaxiController controller;

    @Test
    void enviarUbicacionTaxi() {

        Ubicacion ubicacion = new Ubicacion();

        controller.enviarUbicacionTaxi(ubicacion);

        verify(messagingTemplate)
                .convertAndSend(
                        "/topic/taxi",
                        ubicacion);
    }
}
