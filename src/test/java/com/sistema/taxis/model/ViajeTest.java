package com.sistema.taxis.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ViajeTest {

    @Test
    void constructorDebeInicializarValores() {

        Viaje viaje = new Viaje();

        assertEquals("PENDIENTE", viaje.getEstado());
        assertNotNull(viaje.getFecha());
    }

    @Test
    void gettersYSettersDebenFuncionar() {

        Viaje viaje = new Viaje();

        LocalDateTime fecha =
                LocalDateTime.of(2026, 8, 8, 20, 30);

        viaje.setId(1L);
        viaje.setCliente("Carlos");
        viaje.setOrigen("San Salvador");
        viaje.setDestino("Santa Tecla");
        viaje.setConductor("Juan Perez");
        viaje.setPrecio(10.50);
        viaje.setPlaca("P123456");
        viaje.setVehiculo("Toyota Corolla");
        viaje.setFormaPago("Efectivo");
        viaje.setEstado("FINALIZADO");
        viaje.setFecha(fecha);

        assertEquals(1L, viaje.getId());
        assertEquals("Carlos", viaje.getCliente());
        assertEquals("San Salvador", viaje.getOrigen());
        assertEquals("Santa Tecla", viaje.getDestino());
        assertEquals("Juan Perez", viaje.getConductor());
        assertEquals(10.50, viaje.getPrecio());
        assertEquals("P123456", viaje.getPlaca());
        assertEquals("Toyota Corolla", viaje.getVehiculo());
        assertEquals("Efectivo", viaje.getFormaPago());
        assertEquals("FINALIZADO", viaje.getEstado());
        assertEquals(fecha, viaje.getFecha());
    }

    @Test
    void prePersistDebeCompletarValoresNulos() {

        Viaje viaje = new Viaje();

        viaje.setEstado(null);
        viaje.setFecha(null);

        viaje.prePersist();

        assertEquals("PENDIENTE", viaje.getEstado());
        assertNotNull(viaje.getFecha());
    }

    @Test
    void prePersistNoDebeCambiarValoresExistentes() {

        Viaje viaje = new Viaje();

        LocalDateTime fecha =
                LocalDateTime.of(2026, 8, 8, 15, 0);

        viaje.setEstado("EN CAMINO");
        viaje.setFecha(fecha);

        viaje.prePersist();

        assertEquals("EN CAMINO", viaje.getEstado());
        assertEquals(fecha, viaje.getFecha());
    }
}
