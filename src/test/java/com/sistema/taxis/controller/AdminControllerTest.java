
package com.sistema.taxis.controller;

import com.sistema.taxis.service.ProcesoAutomaticoService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class AdminControllerTest {

    @Test
    void ejecutarCierreManualDebeEjecutarCierre() {

        ProcesoAutomaticoService proceso = mock(ProcesoAutomaticoService.class);

        AdminController controller = new AdminController(proceso);

        String resultado = controller.ejecutarCierreManual();

        assertEquals("redirect:/", resultado);
        verify(proceso).ejecutarAhora();
    }
}


