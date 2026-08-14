
package com.sistema.taxis.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class GpsDTOTest {

    @Test
    void constructorVacioDebeCrearObjeto() {

        GpsDTO gps = new GpsDTO();

        assertNull(gps.getViajeId());
        assertNull(gps.getLatitud());
        assertNull(gps.getLongitud());
        assertNull(gps.getEstado());
    }

    @Test
    void constructorCompletoDebeGuardarDatos() {

        GpsDTO gps = new GpsDTO(
                1L,
                13.6929,
                -89.2182,
                "EN CAMINO"
        );

        assertEquals(1L, gps.getViajeId());
        assertEquals(13.6929, gps.getLatitud());
        assertEquals(-89.2182, gps.getLongitud());
        assertEquals("EN CAMINO", gps.getEstado());
    }

    @Test
    void settersYGettersDebenFuncionar() {

        GpsDTO gps = new GpsDTO();

        gps.setViajeId(10L);
        gps.setLatitud(13.7000);
        gps.setLongitud(-89.2000);
        gps.setEstado("FINALIZADO");

        assertEquals(10L, gps.getViajeId());
        assertEquals(13.7000, gps.getLatitud());
        assertEquals(-89.2000, gps.getLongitud());
        assertEquals("FINALIZADO", gps.getEstado());
    }
}
