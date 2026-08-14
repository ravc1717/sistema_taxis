
package com.sistema.taxis.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ReporteDiarioTest {

    @Test
    void constructorVacioDebeCrearObjeto() {

        ReporteDiario reporte = new ReporteDiario();

        assertNull(reporte.getId());
        assertNull(reporte.getFecha());
        assertNull(reporte.getTotalViajes());
        assertNull(reporte.getTotalIngresos());
        assertNull(reporte.getDetalles());
    }

    @Test
    void settersYGettersDebenFuncionar() {

        ReporteDiario reporte = new ReporteDiario();

        LocalDate fecha = LocalDate.of(2026, 8, 8);
        Integer totalViajes = 15;
        Double totalIngresos = 125.50;

        List<DetalleHistorico> detalles = new ArrayList<>();
        detalles.add(new DetalleHistorico());

        reporte.setFecha(fecha);
        reporte.setTotalViajes(totalViajes);
        reporte.setTotalIngresos(totalIngresos);
        reporte.setDetalles(detalles);

        assertEquals(fecha, reporte.getFecha());
        assertEquals(totalViajes, reporte.getTotalViajes());
        assertEquals(totalIngresos, reporte.getTotalIngresos());
        assertEquals(detalles, reporte.getDetalles());
    }

    @Test
    void listaDeDetallesDebeGuardarLosElementos() {

        ReporteDiario reporte = new ReporteDiario();

        DetalleHistorico detalle = new DetalleHistorico();
        List<DetalleHistorico> detalles = new ArrayList<>();

        detalles.add(detalle);
        reporte.setDetalles(detalles);

        assertEquals(1, reporte.getDetalles().size());
        assertEquals(detalle, reporte.getDetalles().get(0));
    }
}