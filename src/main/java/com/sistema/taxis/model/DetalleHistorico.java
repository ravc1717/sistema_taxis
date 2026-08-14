package com.sistema.taxis.model;


import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "detalle_historico")
public class DetalleHistorico {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name="viaje_id")
    private Long viajeId;


    private String cliente;


    private String origen;


    private String destino;


    private String conductores;


    private String placa;


    private String vehiculo;


    private Double precio;


    private LocalDateTime fecha;



    @ManyToOne
    @JoinColumn(name="reporte_id")
    private ReporteDiario reporte;



    public DetalleHistorico() {

    }



    public Long getId() {
        return id;
    }



    public Long getViajeId() {
        return viajeId;
    }


    public void setViajeId(Long viajeId) {
        this.viajeId = viajeId;
    }



    public String getCliente() {
        return cliente;
    }


    public void setCliente(String cliente) {
        this.cliente = cliente;
    }



    public String getOrigen() {
        return origen;
    }


    public void setOrigen(String origen) {
        this.origen = origen;
    }



    public String getDestino() {
        return destino;
    }


    public void setDestino(String destino) {
        this.destino = destino;
    }



    public String getConductores() {
        return conductores;
    }


    public void setConductores(String conductores) {
        this.conductores = conductores;
    }



    public String getPlaca() {
        return placa;
    }


    public void setPlaca(String placa) {
        this.placa = placa;
    }



    public String getVehiculo() {
        return vehiculo;
    }


    public void setVehiculo(String vehiculo) {
        this.vehiculo = vehiculo;
    }



    public Double getPrecio() {
        return precio;
    }


    public void setPrecio(Double precio) {
        this.precio = precio;
    }



    public LocalDateTime getFecha() {
        return fecha;
    }


    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }



    public ReporteDiario getReporte() {
        return reporte;
    }


    public void setReporte(ReporteDiario reporte) {
        this.reporte = reporte;
    }

}