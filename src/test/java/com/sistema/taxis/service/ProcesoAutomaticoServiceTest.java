
package com.sistema.taxis.service;

import com.sistema.taxis.model.ReporteDiario;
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

class ProcesoAutomaticoServiceTest {

    @Test
    void ejecutarAhoraSinViajes() {

        ViajeRepository viajeRepository = mock(ViajeRepository.class);
        ReporteDiarioRepository reporteRepository = mock(ReporteDiarioRepository.class);
        DetalleHistoricoRepository detalleRepository = mock(DetalleHistoricoRepository.class);

        when(viajeRepository.findAll())
                .thenReturn(Collections.emptyList());

        ProcesoAutomaticoService service =
                new ProcesoAutomaticoService(
                        viajeRepository,
                        reporteRepository,
                        detalleRepository
                );

        service.ejecutarAhora();

        verify(viajeRepository).findAll();

        verify(reporteRepository, never())
                .save(any(ReporteDiario.class));

        verify(detalleRepository, never())
                .save(any());

        verify(viajeRepository, never())
                .deleteAllInBatch();
    }

    @Test
    void ejecutarAhoraConViajes() {

        ViajeRepository viajeRepository = mock(ViajeRepository.class);
        ReporteDiarioRepository reporteRepository = mock(ReporteDiarioRepository.class);
        DetalleHistoricoRepository detalleRepository = mock(DetalleHistoricoRepository.class);

        Viaje viaje = new Viaje();

        viaje.setId(1L);
        viaje.setCliente("Carlos");
        viaje.setOrigen("San Salvador");
        viaje.setDestino("Santa Tecla");
        viaje.setConductor("Juan");
        viaje.setPlaca("P123456");
        viaje.setVehiculo("Toyota");
        viaje.setPrecio(10.0);

        when(viajeRepository.findAll())
                .thenReturn(Collections.singletonList(viaje));

        when(reporteRepository.save(any(ReporteDiario.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProcesoAutomaticoService service =
                new ProcesoAutomaticoService(
                        viajeRepository,
                        reporteRepository,
                        detalleRepository
                );

        service.ejecutarAhora();

        verify(viajeRepository).findAll();

        verify(reporteRepository)
                .save(any(ReporteDiario.class));

        verify(detalleRepository)
                .save(any());

        verify(viajeRepository)
                .deleteAllInBatch();
    }

    @Test
    void servicioDebeCrearseCorrectamente() {

        ViajeRepository viajeRepository = mock(ViajeRepository.class);
        ReporteDiarioRepository reporteRepository = mock(ReporteDiarioRepository.class);
        DetalleHistoricoRepository detalleRepository = mock(DetalleHistoricoRepository.class);

        ProcesoAutomaticoService service =
                new ProcesoAutomaticoService(
                        viajeRepository,
                        reporteRepository,
                        detalleRepository
                );

        assertNotNull(service);
    }
}



