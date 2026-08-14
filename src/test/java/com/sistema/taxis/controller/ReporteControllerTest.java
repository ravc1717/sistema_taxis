
package com.sistema.taxis.controller;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class ReporteControllerTest {

    @Test
    void debeCrearReporteController() {

        ReporteController controller = new ReporteController();

        assertNotNull(controller);
    }
}

