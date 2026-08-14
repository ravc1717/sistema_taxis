
package com.sistema.taxis.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class DetalleHistoricoTest {

    @Test
    void constructorVacioDebeCrearObjeto() {

        DetalleHistorico detalle = new DetalleHistorico();

        assertNull(detalle.getId());
        assertNull(detalle.getViajeId());
        assertNull(detalle.getCliente());
        assertNull(detalle.getOrigen());
        assertNull(detalle.getDestino());
        assertNull(detalle.getConductores());
        assertNull(detalle.getPlaca());
        assertNull(detalle.getVehiculo());
        assertNull(detalle.getPrecio());
        assertNull(detalle.getFecha());
        assertNull(detalle.getReporte());
    }

    @Test
    void settersYGettersDebenFuncionar() {

        DetalleHistorico detalle = new DetalleHistorico();

        Long viajeId = 15L;
        String cliente = "Carlos";
        String origen = "San Salvador";
        String destino = "Santa Tecla";
        String conductores = "Juan Pérez";
        String placa = "P123-456";
        String vehiculo = "Toyota Corolla";
        Double precio = 8.50;
        LocalDateTime fecha = LocalDateTime.of(2026, 8, 8, 20, 30);

        detalle.setViajeId(viajeId);
        detalle.setCliente(cliente);
        detalle.setOrigen(origen);
        detalle.setDestino(destino);
        detalle.setConductores(conductores);
        detalle.setPlaca(placa);
        detalle.setVehiculo(vehiculo);
        detalle.setPrecio(precio);
        detalle.setFecha(fecha);

        assertEquals(viajeId, detalle.getViajeId());
        assertEquals(cliente, detalle.getCliente());
        assertEquals(origen, detalle.getOrigen());
        assertEquals(destino, detalle.getDestino());
        assertEquals(conductores, detalle.getConductores());
        assertEquals(placa, detalle.getPlaca());
        assertEquals(vehiculo, detalle.getVehiculo());
        assertEquals(precio, detalle.getPrecio());
        assertEquals(fecha, detalle.getFecha());
    }

    @Test
    void reporteDebeGuardarYRetornarCorrectamente() {

        DetalleHistorico detalle = new DetalleHistorico();
        ReporteDiario reporte = new ReporteDiario();

        detalle.setReporte(reporte);

        assertEquals(reporte, detalle.getReporte());
    }
}

