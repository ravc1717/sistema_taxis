
package com.sistema.taxis.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import java.net.URI;
import java.util.List;

import jakarta.servlet.http.HttpServletRequest;

import com.sistema.taxis.model.Viaje;
import com.sistema.taxis.service.ViajeService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;
import org.springframework.web.client.RestTemplate;

@ExtendWith(MockitoExtension.class)
class ViajeControllerTest {

    @Mock
    private ViajeService service;

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private HttpServletRequest request;

    @InjectMocks
    private ViajeController controller;

    private Model model;

    @BeforeEach
    void configurar() {
        model = new ExtendedModelMap();

        /*
         * Sustituimos el RestTemplate real por un mock
         * para no realizar peticiones reales a Internet.
         */
        ReflectionTestUtils.setField(
                controller,
                "restTemplate",
                restTemplate
        );
    }

    // --------------------------------------------------
    // PÁGINA PRINCIPAL
    // --------------------------------------------------

    @Test
    void indexLocalDebeMostrarInicio() {

        when(request.getServerName()).thenReturn("localhost");
        when(service.listar()).thenReturn(List.of());

        String resultado = controller.index(request, model);

        assertEquals("inicio", resultado);
        assertNotNull(model.getAttribute("viaje"));
        assertNotNull(model.getAttribute("viajes"));
    }

    @Test
    void indexConIpLocalDebeMostrarInicio() {

        when(request.getServerName()).thenReturn("127.0.0.1");
        when(service.listar()).thenReturn(List.of());

        String resultado = controller.index(request, model);

        assertEquals("inicio", resultado);
    }

    @Test
    void indexDesdeOtroHostDebeRedirigir() {

        when(request.getServerName()).thenReturn("192.168.1.10");

        String resultado = controller.index(request, model);

        assertEquals(
                "redirect:/viaje/solicitud/formulario",
                resultado
        );
    }

    // --------------------------------------------------
    // RECORRIDOS
    // --------------------------------------------------

    @Test
    void recorridosDebeCargarLosViajes() {

        List<Viaje> viajes = List.of(new Viaje());

        when(service.listar()).thenReturn(viajes);

        String resultado = controller.recorridos(model);

        assertEquals("recorridos", resultado);
        assertEquals(viajes, model.getAttribute("viajes"));
        assertEquals(viajes, model.getAttribute("listaViajes"));
    }

    // --------------------------------------------------
    // FORMULARIO
    // --------------------------------------------------

    @Test
    void formularioDebeCrearUnViajeNuevo() {

        String resultado = controller.formulario(model);

        assertEquals("formulario", resultado);
        assertNotNull(model.getAttribute("viaje"));
    }

    // --------------------------------------------------
    // VALIDACIONES DEL REGISTRO
    // --------------------------------------------------

    @Test
    void guardarConClienteVacioDebeMostrarError() {

        Viaje viaje = new Viaje();
        viaje.setCliente(" ");

        String resultado = controller.guardar(viaje, model);

        assertEquals("formulario", resultado);
        assertEquals(
                "Debes escribir el nombre del cliente.",
                model.getAttribute("error")
        );

        verifyNoInteractions(service);
        verifyNoInteractions(restTemplate);
    }

    @Test
    void guardarConOrigenVacioDebeMostrarError() {

        Viaje viaje = new Viaje();
        viaje.setCliente("Carlos");
        viaje.setOrigen(" ");

        String resultado = controller.guardar(viaje, model);

        assertEquals("formulario", resultado);
        assertEquals(
                "Debes escribir la dirección de origen.",
                model.getAttribute("error")
        );

        verifyNoInteractions(restTemplate);
    }

    @Test
    void guardarConDestinoVacioDebeMostrarError() {

        Viaje viaje = new Viaje();
        viaje.setCliente("Carlos");
        viaje.setOrigen("San Salvador");
        viaje.setDestino(" ");

        String resultado = controller.guardar(viaje, model);

        assertEquals("formulario", resultado);
        assertEquals(
                "Debes escribir la dirección de destino.",
                model.getAttribute("error")
        );

        verifyNoInteractions(restTemplate);
    }

    // --------------------------------------------------
    // REGISTRO EXITOSO
    // --------------------------------------------------

    @Test
    void guardarConCoordenadasDebeRegistrarViaje() {

        Viaje viaje = new Viaje();

        viaje.setCliente("Carlos");
        viaje.setOrigen("San Salvador");
        viaje.setDestino("Santa Tecla");

        when(restTemplate.exchange(
                any(URI.class),
                eq(HttpMethod.GET),
                any(HttpEntity.class),
                eq(String.class)
        )).thenReturn(
                ResponseEntity.ok(
                        "[{\"lat\":\"13.6929\",\"lon\":\"-89.2182\"}]"
                )
        );

        when(service.guardar(any(Viaje.class)))
                .thenAnswer(invocacion -> invocacion.getArgument(0));

        String resultado = controller.guardar(viaje, model);

        assertEquals("redirect:/viaje/panel", resultado);

        assertNotNull(viaje.getOrigenLatLng());
        assertNotNull(viaje.getDestinoLatLng());

        assertEquals("PENDIENTE", viaje.getEstado());

        verify(service, times(1)).guardar(viaje);

        verify(restTemplate, times(2)).exchange(
                any(URI.class),
                eq(HttpMethod.GET),
                any(HttpEntity.class),
                eq(String.class)
        );
    }

    // --------------------------------------------------
    // GEOCODIFICACIÓN SIN RESULTADOS
    // --------------------------------------------------

    @Test
    void guardarSinCoordenadasDebeMostrarError() {

        Viaje viaje = new Viaje();

        viaje.setCliente("Carlos");
        viaje.setOrigen("San Salvador");
        viaje.setDestino("Santa Tecla");

        when(restTemplate.exchange(
                any(URI.class),
                eq(HttpMethod.GET),
                any(HttpEntity.class),
                eq(String.class)
        )).thenReturn(ResponseEntity.ok("[]"));

        String resultado = controller.guardar(viaje, model);

        assertEquals("formulario", resultado);
        assertNotNull(model.getAttribute("error"));

        verify(service, never()).guardar(any(Viaje.class));
    }

    // --------------------------------------------------
    // PANEL
    // --------------------------------------------------

    @Test
    void panelDebeMostrarLosViajes() {

        List<Viaje> viajes = List.of(new Viaje());

        when(service.listar()).thenReturn(viajes);

        String resultado = controller.panel(model);

        assertEquals("panel", resultado);
        assertEquals(viajes, model.getAttribute("viajes"));
    }

    // --------------------------------------------------
    // CAMBIO DE ESTADO
    // --------------------------------------------------

    @Test
    void cambiarEstadoDebeActualizarYRedirigir() {

        String resultado = controller.cambiarEstado(
                1L,
                "APROBADO"
        );

        assertEquals("redirect:/viaje/panel", resultado);

        verify(service).cambiarEstado(1L, "APROBADO");
    }

    // --------------------------------------------------
    // ELIMINACIÓN
    // --------------------------------------------------

    @Test
    void eliminarDebeBorrarYRedirigir() {

        String resultado = controller.eliminar(1L);

        assertEquals("redirect:/viaje/panel", resultado);

        verify(service).eliminar(1L);
    }

    // --------------------------------------------------
    // RECUPERACIÓN DE COORDENADAS
    // --------------------------------------------------

    @Test
    void recuperarCoordenadasDebeOmitirViajesCompletos() {

        Viaje viaje = new Viaje();

        viaje.setOrigenLatLng("13.6929,-89.2182");
        viaje.setDestinoLatLng("13.6769,-89.2797");

        when(service.listar()).thenReturn(List.of(viaje));

        String resultado = controller.recuperarCoordenadas(model);

        assertEquals("recorridos", resultado);

        assertEquals(0, model.getAttribute("actualizados"));
        assertEquals(0, model.getAttribute("sinResolver"));

        verify(service, never()).guardar(any(Viaje.class));
        verifyNoInteractions(restTemplate);
    }

    @Test
    void recuperarCoordenadasDebeActualizarViajeIncompleto() {

        Viaje viaje = new Viaje();

        viaje.setOrigen("San Salvador");
        viaje.setDestino("Santa Tecla");

        when(service.listar()).thenReturn(List.of(viaje));

        when(restTemplate.exchange(
                any(URI.class),
                eq(HttpMethod.GET),
                any(HttpEntity.class),
                eq(String.class)
        )).thenReturn(
                ResponseEntity.ok(
                        "[{\"lat\":\"13.6929\",\"lon\":\"-89.2182\"}]"
                )
        );

        when(service.guardar(any(Viaje.class)))
                .thenAnswer(invocacion -> invocacion.getArgument(0));

        String resultado = controller.recuperarCoordenadas(model);

        assertEquals("recorridos", resultado);

        assertEquals(1, model.getAttribute("actualizados"));
        assertEquals(0, model.getAttribute("sinResolver"));

        assertNotNull(viaje.getOrigenLatLng());
        assertNotNull(viaje.getDestinoLatLng());

        verify(service).guardar(viaje);
    }
}
        