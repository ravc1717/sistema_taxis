package com.sistema.taxis.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.util.List;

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
class RecorridosControllerTest {

    @Mock
    private ViajeRepository viajeRepository;

    @InjectMocks
    private RecorridosController controller;

    @Test
    void mostrarRecorridos() {

        when(viajeRepository.findAll())
                .thenReturn(List.of(new Viaje()));

        Model model = new ConcurrentModel();

        String vista = controller.mostrarRecorridos(model);

        assertEquals("recorridos", vista);
        assertNotNull(model.getAttribute("listaViajes"));
    }

    @Test
    void mostrarRecorridosViajes() {

        when(viajeRepository.findAll())
                .thenReturn(List.of(new Viaje()));

        Model model = new ConcurrentModel();

        String vista =
                controller.mostrarRecorridosViajes(model);

        assertEquals("recorridos_viajes", vista);
        assertNotNull(model.getAttribute("listaViajes"));
    }
}