
package com.sistema.taxis.controller;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InduccionControllerTest {

    @Test
    void induccionDebeRetornarVistaInduccion() {

        InduccionController controller = new InduccionController();

        String resultado = controller.induccion();

        assertEquals("induccion", resultado);
    }
}

