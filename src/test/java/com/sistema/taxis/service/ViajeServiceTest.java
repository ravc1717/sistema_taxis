
package com.sistema.taxis.service;

import com.sistema.taxis.model.Viaje;
import com.sistema.taxis.repository.ViajeRepository;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

class ViajeServiceTest {

    @Test
    void listarDebeRetornarLosViajes() {

        ViajeRepository repo = mock(ViajeRepository.class);

        Viaje viaje = new Viaje();

        when(repo.findAll())
                .thenReturn(Collections.singletonList(viaje));

        ViajeService service = new ViajeService(repo);

        var resultado = service.listar();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals(viaje, resultado.get(0));

        verify(repo).findAll();
    }

    @Test
    void guardarDebeAsignarEstadoPendiente() {

        ViajeRepository repo = mock(ViajeRepository.class);

        Viaje viaje = new Viaje();
        viaje.setEstado(null);

        when(repo.save(viaje))
                .thenReturn(viaje);

        ViajeService service = new ViajeService(repo);

        Viaje resultado = service.guardar(viaje);

        assertNotNull(resultado);
        assertEquals("PENDIENTE", viaje.getEstado());

        verify(repo).save(viaje);
    }

    @Test
    void guardarDebeConservarEstadoExistente() {

        ViajeRepository repo = mock(ViajeRepository.class);

        Viaje viaje = new Viaje();
        viaje.setEstado("EN CAMINO");

        when(repo.save(viaje))
                .thenReturn(viaje);

        ViajeService service = new ViajeService(repo);

        Viaje resultado = service.guardar(viaje);

        assertEquals("EN CAMINO", resultado.getEstado());

        verify(repo).save(viaje);
    }

    @Test
    void eliminarDebeEliminarPorId() {

        ViajeRepository repo = mock(ViajeRepository.class);

        ViajeService service = new ViajeService(repo);

        service.eliminar(5L);

        verify(repo).deleteById(5L);
    }

    @Test
    void cambiarEstadoDebeActualizarViaje() {

        ViajeRepository repo = mock(ViajeRepository.class);

        Viaje viaje = new Viaje();
        viaje.setEstado("PENDIENTE");

        when(repo.findById(1L))
                .thenReturn(Optional.of(viaje));

        when(repo.save(viaje))
                .thenReturn(viaje);

        ViajeService service = new ViajeService(repo);

        service.cambiarEstado(1L, "FINALIZADO");

        assertEquals("FINALIZADO", viaje.getEstado());

        verify(repo).findById(1L);
        verify(repo).save(viaje);
    }

    @Test
    void cambiarEstadoNoDebeGuardarSiNoExiste() {

        ViajeRepository repo = mock(ViajeRepository.class);

        when(repo.findById(99L))
                .thenReturn(Optional.empty());

        ViajeService service = new ViajeService(repo);

        service.cambiarEstado(99L, "FINALIZADO");

        verify(repo).findById(99L);
        verify(repo, never()).save(any(Viaje.class));
    }
}

