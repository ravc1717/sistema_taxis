
package com.sistema.taxis.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "viaje")
public class Viaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cliente;

    private String origen;

    private String destino;

    private String conductor;

    private double precio;

    private String placa;

    private String vehiculo;

    @jakarta.persistence.Column(name = "forma_pago", length = 30)
    private String formaPago;

    private String estado;

    private LocalDateTime fecha;


    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public Viaje() {

        this.estado = "PENDIENTE";
        this.fecha = LocalDateTime.now();

    }


    // ==========================================
    // PRE GUARDADO
    // ==========================================

    @PrePersist
    public void prePersist() {

        if (estado == null) {
            estado = "PENDIENTE";
        }

        if (fecha == null) {
            fecha = LocalDateTime.now();
        }

    }


    // ==========================================
    // ID
    // ==========================================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    // ==========================================
    // CLIENTE
    // ==========================================

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }


    // ==========================================
    // ORIGEN
    // ==========================================

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }


    // ==========================================
    // DESTINO
    // ==========================================

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }


    // ==========================================
    // CONDUCTOR
    // ==========================================

    public String getConductor() {
        return conductor;
    }

    public void setConductor(String conductor) {
        this.conductor = conductor;
    }


    // ==========================================
    // PRECIO
    // ==========================================

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }


    // ==========================================
    // PLACA
    // ==========================================

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }


    // ==========================================
    // VEHICULO
    // ==========================================

    public String getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(String vehiculo) {
        this.vehiculo = vehiculo;
    }


    // ==========================================
    // FORMA DE PAGO
    // ==========================================

    public String getFormaPago() {
        return formaPago;
    }

    public void setFormaPago(String formaPago) {
        this.formaPago = formaPago;
    }


    // ==========================================
    // ESTADO
    // ==========================================

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }


    // ==========================================
    // FECHA
    // ==========================================

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

}
