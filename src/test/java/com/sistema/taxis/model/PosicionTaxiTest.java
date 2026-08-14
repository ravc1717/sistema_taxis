
package com.sistema.taxis.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PosicionTaxiTest {

    @Test
    void constructorVacioDebeCrearObjeto() {

        PosicionTaxi posicion = new PosicionTaxi();

        assertEquals(0.0, posicion.getLat());
        assertEquals(0.0, posicion.getLng());
    }

    @Test
    void constructorConParametrosDebeGuardarDatos() {

        PosicionTaxi posicion = new PosicionTaxi(
                13.6929,
                -89.2182
        );

        assertEquals(13.6929, posicion.getLat());
        assertEquals(-89.2182, posicion.getLng());
    }

    @Test
    void settersYGettersDebenFuncionar() {

        PosicionTaxi posicion = new PosicionTaxi();

        posicion.setLat(13.7000);
        posicion.setLng(-89.2000);

        assertEquals(13.7000, posicion.getLat());
        assertEquals(-89.2000, posicion.getLng());
    }
}

