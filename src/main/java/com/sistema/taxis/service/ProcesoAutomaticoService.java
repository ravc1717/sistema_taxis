package com.sistema.taxis.service;

import com.sistema.taxis.model.DetalleHistorico;
import com.sistema.taxis.model.ReporteDiario;
import com.sistema.taxis.model.Viaje;

import com.sistema.taxis.repository.DetalleHistoricoRepository;
import com.sistema.taxis.repository.ReporteDiarioRepository;
import com.sistema.taxis.repository.ViajeRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class ProcesoAutomaticoService {


    private final ViajeRepository viajeRepository;

    private final ReporteDiarioRepository reporteRepository;

    private final DetalleHistoricoRepository detalleRepository;



    public ProcesoAutomaticoService(
            ViajeRepository viajeRepository,
            ReporteDiarioRepository reporteRepository,
            DetalleHistoricoRepository detalleRepository) {

        this.viajeRepository = viajeRepository;
        this.reporteRepository = reporteRepository;
        this.detalleRepository = detalleRepository;

    }



    @Transactional
    public void ejecutarAhora() {


        List<Viaje> viajes = viajeRepository.findAll();


        if (viajes.isEmpty()) {

            return;

        }



        double total = viajes.stream()
                .mapToDouble(Viaje::getPrecio)
                .sum();



        ReporteDiario reporte = new ReporteDiario();

        reporte.setFecha(LocalDate.now());

        reporte.setTotalViajes(viajes.size());

        reporte.setTotalIngresos(total);


        reporteRepository.save(reporte);



        for (Viaje viaje : viajes) {


            DetalleHistorico detalle = new DetalleHistorico();


            detalle.setViajeId(viaje.getId());

            detalle.setCliente(viaje.getCliente());

            detalle.setOrigen(viaje.getOrigen());

            detalle.setDestino(viaje.getDestino());

            detalle.setConductores(viaje.getConductor());

            detalle.setPlaca(viaje.getPlaca());

            detalle.setVehiculo(viaje.getVehiculo());

            detalle.setPrecio(viaje.getPrecio());

            detalle.setFecha(viaje.getFecha());

            detalle.setReporte(reporte);



            detalleRepository.save(detalle);


        }



        // LIMPIAR VIAJES DEL DIA
        viajeRepository.deleteAllInBatch();


    }



	public void ejecutarCierre() {
		// TODO Auto-generated method stub
		
	}

}