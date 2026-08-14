
package com.sistema.taxis.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ViajeDTOTest {

    @Test
    void constructorDebeGuardarLosDatos() {

        Viaje viaje = new Viaje();
        Double acumulado = 150.50;

        ViajeDTO dto = new ViajeDTO(viaje, acumulado);

        assertEquals(viaje, dto.getViaje());
        assertEquals(acumulado, dto.getAcumulado());
    }

    @Test
    void settersYGettersDebenFuncionar() {

        ViajeDTO dto = new ViajeDTO(null, null);

        Viaje viaje = new Viaje();
        Double acumulado = 250.75;

        dto.setViaje(viaje);
        dto.setAcumulado(acumulado);

        assertEquals(viaje, dto.getViaje());
        assertEquals(acumulado, dto.getAcumulado());
    }

    @Test
    void constructorDebeAceptarValoresNulos() {

        ViajeDTO dto = new ViajeDTO(null, null);

        assertNull(dto.getViaje());
        assertNull(dto.getAcumulado());
    }
}
