
package com.sistema.taxis.service;

import org.junit.jupiter.api.Test;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class TaxiMovimientoServiceTest {

    @Test
    void enviarMovimientoDebeEnviarLosDatos() {

        SimpMessagingTemplate template =
                mock(SimpMessagingTemplate.class);

        TaxiMovimientoService service =
                new TaxiMovimientoService(template);

        service.enviarMovimiento(13.6929, -89.2182);

        verify(template).convertAndSend(
                eq("/topic/taxi"),
                any(TaxiMovimientoService.MovimientoTaxi.class)
        );
    }

    @Test
    void movimientoTaxiDebeGuardarLatitudYLongitud() {

        TaxiMovimientoService.MovimientoTaxi movimiento =
                new TaxiMovimientoService.MovimientoTaxi(
                        13.6929,
                        -89.2182
                );

        assertEquals(13.6929, movimiento.lat());
        assertEquals(-89.2182, movimiento.lng());
    }
}


