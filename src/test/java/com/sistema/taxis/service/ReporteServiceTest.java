
package com.sistema.taxis.service;

import com.sistema.taxis.model.Viaje;
import com.sistema.taxis.repository.DetalleHistoricoRepository;
import com.sistema.taxis.repository.ReporteDiarioRepository;
import com.sistema.taxis.repository.ViajeRepository;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ReporteServiceTest {

    @Test
    void cerrarDiaSinViajes() {

        ViajeRepository viajeRepository =
                mock(ViajeRepository.class);

        DetalleHistoricoRepository detalleRepository =
                mock(DetalleHistoricoRepository.class);

        ReporteDiarioRepository reporteRepository =
                mock(ReporteDiarioRepository.class);

        when(viajeRepository.findAll())
                .thenReturn(Collections.emptyList());

        ReporteService service = new ReporteService(
                viajeRepository,
                detalleRepository,
                reporteRepository
        );

        service.cerrarDia();

        verify(viajeRepository).findAll();

        verify(reporteRepository, never())
                .save(any());

        verify(detalleRepository, never())
                .save(any());

        verify(viajeRepository, never())
                .deleteAll();
    }

    @Test
    void cerrarDiaConViajes() {

        ViajeRepository viajeRepository =
                mock(ViajeRepository.class);

        DetalleHistoricoRepository detalleRepository =
                mock(DetalleHistoricoRepository.class);

        ReporteDiarioRepository reporteRepository =
                mock(ReporteDiarioRepository.class);

        Viaje viaje = new Viaje();

        viaje.setId(1L);
        viaje.setCliente("Carlos");
        viaje.setOrigen("San Salvador");
        viaje.setDestino("Santa Tecla");
        viaje.setConductor("Juan");
        viaje.setPlaca("P123456");
        viaje.setVehiculo("Toyota Corolla");
        viaje.setPrecio(10.0);

        when(viajeRepository.findAll())
                .thenReturn(Collections.singletonList(viaje));

        when(reporteRepository.save(any()))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ReporteService service = new ReporteService(
                viajeRepository,
                detalleRepository,
                reporteRepository
        );

        service.cerrarDia();

        verify(viajeRepository).findAll();

        verify(reporteRepository)
                .save(any());

        verify(detalleRepository)
                .save(any());

        verify(viajeRepository)
                .deleteAll();
    }

    @Test
    void servicioDebeCrearseCorrectamente() {

        ViajeRepository viajeRepository =
                mock(ViajeRepository.class);

        DetalleHistoricoRepository detalleRepository =
                mock(DetalleHistoricoRepository.class);

        ReporteDiarioRepository reporteRepository =
                mock(ReporteDiarioRepository.class);

        ReporteService service = new ReporteService(
                viajeRepository,
                detalleRepository,
                reporteRepository
        );

        assertNotNull(service);
    }
}
