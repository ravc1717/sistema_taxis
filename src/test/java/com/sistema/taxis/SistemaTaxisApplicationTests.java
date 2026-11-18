package com.sistema.taxis;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

class SistemaTaxisApplicationTests {

    @Test
    void applicationDebeCrearse() {

        SistemaTaxisApplication app =
                new SistemaTaxisApplication();

        assertNotNull(app);
    }

    @Test
    void claseExiste() {

        assertNotNull(
                SistemaTaxisApplication.class);
    }
}