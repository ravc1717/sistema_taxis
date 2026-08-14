package com.sistema.taxis.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sistema.taxis.model.DetalleHistorico;
import com.sistema.taxis.model.ReporteDiario;
import com.sistema.taxis.model.Viaje;
import com.sistema.taxis.repository.DetalleHistoricoRepository;
import com.sistema.taxis.repository.ReporteDiarioRepository;
import com.sistema.taxis.repository.ViajeRepository;

@Service
public class ReporteService {

    private final ViajeRepository viajeRepository;
    private final DetalleHistoricoRepository detalleRepository;
    private final ReporteDiarioRepository reporteRepository;


    public ReporteService(
            ViajeRepository viajeRepository,
            DetalleHistoricoRepository detalleRepository,
            ReporteDiarioRepository reporteRepository) {

        this.viajeRepository = viajeRepository;
        this.detalleRepository = detalleRepository;
        this.reporteRepository = reporteRepository;
    }


    public void cerrarDia() {


        List<Viaje> viajes = viajeRepository.findAll();


        if(viajes.isEmpty()) {
            return;
        }


        double total = 0;


        for(Viaje v : viajes) {

            total += v.getPrecio();

        }


        ReporteDiario reporte = new ReporteDiario();

        reporte.setFecha(LocalDate.now());
        reporte.setTotalViajes(viajes.size());
        reporte.setTotalIngresos(total);


        reporte = reporteRepository.save(reporte);



        for(Viaje v : viajes) {


            DetalleHistorico detalle = new DetalleHistorico();


            detalle.setViajeId(v.getId());

            detalle.setCliente(v.getCliente());

            detalle.setOrigen(v.getOrigen());

            detalle.setDestino(v.getDestino());


            // conductor
            detalle.setConductores(v.getConductor());


            // IMPORTANTE
            // copia placa y vehiculo
            detalle.setPlaca(v.getPlaca());

            detalle.setVehiculo(v.getVehiculo());


            detalle.setPrecio(v.getPrecio());

            detalle.setFecha(v.getFecha());


            detalle.setReporte(reporte);



            detalleRepository.save(detalle);

        }



        // LIMPIAR VIAJES DEL DIA
        viajeRepository.deleteAll();


    }

}