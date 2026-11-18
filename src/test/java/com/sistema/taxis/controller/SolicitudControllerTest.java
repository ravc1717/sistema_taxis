package com.sistema.taxis.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.any;

import com.sistema.taxis.model.Viaje;
import com.sistema.taxis.repository.ViajeRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

@ExtendWith(MockitoExtension.class)
class SolicitudControllerTest {

    @Mock
    private ViajeRepository viajeRepository;

    @InjectMocks
    private SolicitudController controller;

    @Test
    void mostrarFormulario() {

        Model model = new ConcurrentModel();

        String vista = controller.mostrarFormulario(model);

        assertEquals("solicitar", vista);
        assertNotNull(model.getAttribute("viaje"));
    }

    @Test
    void procesarFormulario() {

        Viaje viaje = new Viaje();

        when(viajeRepository.save(any(Viaje.class)))
                .thenReturn(viaje);

        Model model = new ConcurrentModel();

        String vista =
                controller.procesarFormulario(
                        viaje,
                        model);

        assertEquals("confirmacion", vista);

        assertNotNull(model.getAttribute("mensaje"));
    }
}
