
package com.sistema.taxis.controller;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MapaControllerTest {

    @Test
    void mapaDebeRetornarVistaMapa() {

        MapaController controller = new MapaController();

        String resultado = controller.mapa();

        assertEquals("mapa", resultado);
    }
}


