
package com.sistema.taxis.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class CocomoModeloTest {

    @Test
    void mainDebeEjecutarseCorrectamente() {

        assertDoesNotThrow(() -> {
            CocomoModelo.main(new String[]{});
        });
    }
}






