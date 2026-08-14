
package com.sistema.taxis.controller;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PresentacionControllerTest {

    @Test
    void presentacionDebeRetornarVistaPresentacion() {

        PresentacionController controller = new PresentacionController();

        String resultado = controller.presentacion();

        assertEquals("presentacion", resultado);
    }
}

