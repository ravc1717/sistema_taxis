package com.sistema.taxis.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;

import java.util.List;
import java.util.Map;

import com.sistema.taxis.model.Viaje;
import com.sistema.taxis.service.ViajeService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.messaging.simp.SimpMessagingTemplate;

@ExtendWith(MockitoExtension.class)
class ViajeRestControllerTest {

    @Mock
    private ViajeService service;

    @Mock
    private SimpMessagingTemplate messagingTemplate;

    @InjectMocks
    private ViajeRestController controller;

    @Test
    void listarDebeRetornarViajes() {

        when(service.listar())
                .thenReturn(List.of(new Viaje()));

        List<Viaje> resultado = controller.listar();

        assertEquals(1, resultado.size());

        verify(service).listar();
    }

    @Test
    void crearDebeAsignarEstadoPendiente() {

        Viaje viaje = new Viaje();

        Viaje guardado = new Viaje();
        guardado.setEstado("PENDIENTE");

        when(service.guardar(any(Viaje.class)))
                .thenReturn(guardado);

        Viaje resultado = controller.crear(viaje);

        assertEquals(
                "PENDIENTE",
                resultado.getEstado());

        verify(service).guardar(any(Viaje.class));
    }

    @Test
    void crearDebeMantenerEstadoExistente() {

        Viaje viaje = new Viaje();
        viaje.setEstado("COMPLETADO");

        when(service.guardar(any(Viaje.class)))
                .thenReturn(viaje);

        Viaje resultado = controller.crear(viaje);

        assertEquals(
                "COMPLETADO",
                resultado.getEstado());
    }

    @Test
    void actualizarEstadoCorrectamente() {

        Viaje viaje = new Viaje();
        viaje.setEstado("PENDIENTE");

        when(service.buscarPorId(1L))
                .thenReturn(viaje);

        Viaje actualizado = new Viaje();
        actualizado.setEstado("COMPLETADO");

        when(service.guardar(any(Viaje.class)))
                .thenReturn(actualizado);

        Viaje resultado =
                controller.actualizarEstado(
                        1L,
                        Map.of("estado", "COMPLETADO"));

        assertEquals(
                "COMPLETADO",
                resultado.getEstado());

        verify(service).buscarPorId(1L);
        verify(service).guardar(any(Viaje.class));
    }

    @Test
    void actualizarEstadoDebeLanzarExcepcion() {

        when(service.buscarPorId(1L))
                .thenReturn(null);

        assertThrows(
                RuntimeException.class,
                () -> controller.actualizarEstado(
                        1L,
                        Map.of("estado", "COMPLETADO")));
    }
}