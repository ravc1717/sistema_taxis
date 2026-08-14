
package com.sistema.taxis.controller;

import com.sistema.taxis.model.Viaje;
import com.sistema.taxis.service.ViajeService;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ViajeControllerTest {

    @Test
    void indexDebeMostrarIndex() {

        ViajeService service = mock(ViajeService.class);
        when(service.listar()).thenReturn(java.util.Collections.emptyList());

        ViajeController controller = new ViajeController(service);
        Model model = new ExtendedModelMap();

        String resultado = controller.index(model);

        assertEquals("index", resultado);
        assertNotNull(model.getAttribute("viajes"));
        assertNotNull(model.getAttribute("viaje"));
        verify(service).listar();
    }

    @Test
    void solicitarDebeMostrarSolicitar() {

        ViajeService service = mock(ViajeService.class);
        ViajeController controller = new ViajeController(service);
        Model model = new ExtendedModelMap();

        String resultado = controller.solicitar(model);

        assertEquals("solicitar", resultado);
        assertNotNull(model.getAttribute("viaje"));
    }

    @Test
    void recorridosDebeMostrarRecorridos() {

        ViajeService service = mock(ViajeService.class);
        when(service.listar()).thenReturn(java.util.Collections.emptyList());

        ViajeController controller = new ViajeController(service);
        Model model = new ExtendedModelMap();

        String resultado = controller.recorridos(model);

        assertEquals("recorridos", resultado);
        assertNotNull(model.getAttribute("viajes"));
        verify(service).listar();
    }

    @Test
    void guardarDebeGuardarViaje() {

        ViajeService service = mock(ViajeService.class);
        ViajeController controller = new ViajeController(service);

        Viaje viaje = new Viaje();

        String resultado = controller.guardar(viaje);

        assertEquals("redirect:/", resultado);
        assertEquals("PENDIENTE", viaje.getEstado());
        verify(service).guardar(viaje);
    }

    @Test
    void guardarSolicitudDebeGuardarViaje() {

        ViajeService service = mock(ViajeService.class);
        ViajeController controller = new ViajeController(service);

        Viaje viaje = new Viaje();

        String resultado = controller.guardarSolicitud(viaje);

        assertEquals("redirect:/", resultado);
        assertEquals("PENDIENTE", viaje.getEstado());
        verify(service).guardar(viaje);
    }

    @Test
    void cambiarEstadoDebeCambiarEstado() {

        ViajeService service = mock(ViajeService.class);
        ViajeController controller = new ViajeController(service);

        String resultado = controller.cambiarEstado(1L, "FINALIZADO");

        assertEquals("redirect:/", resultado);
        verify(service).cambiarEstado(1L, "FINALIZADO");
    }

    @Test
    void eliminarDebeEliminarViaje() {

        ViajeService service = mock(ViajeService.class);
        ViajeController controller = new ViajeController(service);

        String resultado = controller.eliminar(1L);

        assertEquals("redirect:/", resultado);
        verify(service).eliminar(1L);
    }
}


