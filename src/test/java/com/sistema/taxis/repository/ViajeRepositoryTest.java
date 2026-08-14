
package com.sistema.taxis.repository;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ViajeRepositoryTest {

    @Test
    void repositorioDebeSerUnaInterfaz() {

        assertTrue(ViajeRepository.class.isInterface());
    }
}

