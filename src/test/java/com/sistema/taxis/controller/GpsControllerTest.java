
package com.sistema.taxis.controller;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class GpsControllerTest {

    @Test
    void recibirGPSDebeDevolverLaPosicion() {

        GpsController controller = new GpsController();

        GpsController.Posicion posicion = new GpsController.Posicion();

        posicion.setLat(13.6929);
        posicion.setLng(-89.2182);

        GpsController.Posicion resultado = controller.recibirGPS(posicion);

        assertNotNull(resultado);
        assertEquals(13.6929, resultado.getLat());
        assertEquals(-89.2182, resultado.getLng());
    }

    @Test
    void posicionDebeGuardarLatitudYLongitud() {

        GpsController.Posicion posicion = new GpsController.Posicion();

        posicion.setLat(13.7000);
        posicion.setLng(-89.2000);

        assertEquals(13.7000, posicion.getLat());
        assertEquals(-89.2000, posicion.getLng());
    }
}

