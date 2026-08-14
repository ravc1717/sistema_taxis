
package com.sistema.taxis.repository;

import com.sistema.taxis.model.ReporteDiario;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ReporteDiarioRepositoryTest {

    @Test
    void repositorioDebeExistir() {

        assertTrue(ReporteDiarioRepository.class.isInterface());
    }
}

