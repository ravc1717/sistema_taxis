package com.sistema.taxis.controller;

import com.sistema.taxis.service.ProcesoAutomaticoService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class AdminControllerTest {

    @InjectMocks
    private AdminController adminController;

    @Mock
    private ProcesoAutomaticoService procesoAutomaticoService;

    @Test
    void ejecutarCierreManualDebeEjecutarAhora() {
        adminController.ejecutarCierreManual();
        verify(procesoAutomaticoService).ejecutarAhora();
    }
}

