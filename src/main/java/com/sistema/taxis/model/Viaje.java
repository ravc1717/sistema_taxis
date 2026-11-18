
package com.sistema.taxis.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import jakarta.persistence.Column;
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

    @Column(name = "cliente")
    private String cliente;

    @Column(name = "origen")
    private String origen;

    @Column(name = "destino")
    private String destino;

    @Column(name = "conductor")
    private String conductor;

    @Column(name = "precio")
    private double precio;

    @Column(name = "placa")
    private String placa;

    @Column(name = "vehiculo")
    private String vehiculo;

    @Column(name = "forma_pago", length = 30)
    private String formaPago;

    @Column(name = "estado")
    private String estado;

    @Column(name = "fecha")
    private LocalDateTime fecha;

    @Column(name = "origen_lat_lng", length = 50)
    private String origenLatLng;

    @Column(name = "destino_lat_lng", length = 50)
    private String destinoLatLng;

    public Viaje() {
        this.estado = "PENDIENTE";
        this.fecha = LocalDateTime.now();
    }

    @PrePersist
    public void prePersist() {
        if (estado == null || estado.isBlank()) {
            estado = "PENDIENTE";
        }

        if (fecha == null) {
            fecha = LocalDateTime.now();
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getConductor() {
        return conductor;
    }

    public void setConductor(String conductor) {
        this.conductor = conductor;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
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

    public String getFormaPago() {
        return formaPago;
    }

    public void setFormaPago(String formaPago) {
        this.formaPago = formaPago;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getFechaFormateada() {
        if (fecha == null) {
            return "";
        }

        return fecha.format(
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
        );
    }

    public String getOrigenLatLng() {
        return origenLatLng;
    }

    public void setOrigenLatLng(String origenLatLng) {
        this.origenLatLng = origenLatLng;
    }

    public String getDestinoLatLng() {
        return destinoLatLng;
    }

    public void setDestinoLatLng(String destinoLatLng) {
        this.destinoLatLng = destinoLatLng;
    }
}