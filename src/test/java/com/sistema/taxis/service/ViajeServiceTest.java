package com.sistema.taxis.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import com.sistema.taxis.model.Viaje;
import com.sistema.taxis.repository.ViajeRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ViajeServiceTest {

    @Mock
    private ViajeRepository repository;

    @InjectMocks
    private ViajeService service;

    @Test
    void listarDebeRetornarLista() {

        when(repository.findAll())
                .thenReturn(List.of(new Viaje()));

        List<Viaje> viajes = service.listar();

        assertEquals(1, viajes.size());

        verify(repository).findAll();
    }

    @Test
    void guardarDebeRetornarViajeGuardado() {

        Viaje viaje = new Viaje();

        when(repository.save(viaje))
                .thenReturn(viaje);

        Viaje resultado = service.guardar(viaje);

        assertNotNull(resultado);

        verify(repository).save(viaje);
    }

    @Test
    void guardarNuloDebeLanzarExcepcion() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.guardar(null));
    }

    @Test
    void buscarPorIdExistente() {

        Viaje viaje = new Viaje();

        when(repository.findById(1L))
                .thenReturn(Optional.of(viaje));

        Viaje resultado =
                service.buscarPorId(1L);

        assertNotNull(resultado);
    }

    @Test
    void buscarPorIdInexistente() {

        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        Viaje resultado =
                service.buscarPorId(1L);

        assertNull(resultado);
    }

    @Test
    void cambiarEstadoCuandoExiste() {

        Viaje viaje = new Viaje();
        viaje.setEstado("PENDIENTE");

        when(repository.findById(1L))
                .thenReturn(Optional.of(viaje));

        service.cambiarEstado(
                1L,
                "COMPLETADO");

        assertEquals(
                "COMPLETADO",
                viaje.getEstado());

        verify(repository).save(viaje);
    }

    @Test
    void cambiarEstadoCuandoNoExiste() {

        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        service.cambiarEstado(
                1L,
                "COMPLETADO");

        verify(repository, never())
                .save(any());
    }

    @Test
    void eliminarDebeLlamarRepository() {

        service.eliminar(1L);

        verify(repository)
                .deleteById(1L);
    }
}