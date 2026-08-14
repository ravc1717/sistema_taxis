
package com.sistema.taxis.repository;

import com.sistema.taxis.model.DetalleHistorico;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class DetalleHistoricoRepositoryTest {

    @Test
    void repositorioDebeExistir() {

        DetalleHistoricoRepository repository = null;

        assertNotNull(DetalleHistoricoRepository.class);
    }
}

