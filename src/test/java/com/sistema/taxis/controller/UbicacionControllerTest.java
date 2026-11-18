package com.sistema.taxis.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.sistema.taxis.model.Ubicacion;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

class UbicacionControllerTest {

    @Test
    void actualizarUbicacion() {

        UbicacionController controller =
                new UbicacionController();

        Ubicacion ubicacion =
                new Ubicacion();

        ResponseEntity<String> respuesta =
                controller.actualizarUbicacion(
                        ubicacion);

        assertEquals(
                "Ubicación recibida",
                respuesta.getBody());
    }
}
